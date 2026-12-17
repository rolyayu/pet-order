package org.rolyayu.stockservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.rolyayu.stockservice.domain.Product;
import org.rolyayu.stockservice.domain.ProductQuantityType;
import org.rolyayu.stockservice.domain.dictionaries.QuantityTypes;
import org.rolyayu.stockservice.exceptions.IncorrectQuantityTypesException;
import org.rolyayu.stockservice.exceptions.NotEnoughProductsException;
import org.rolyayu.stockservice.exceptions.ProductsNotFoundException;
import org.rolyayu.stockservice.exceptions.ReserveException;
import org.rolyayu.stockservice.repo.ProductRepository;
import org.rolyayu.stockservice.repo.QuantityTypesRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {
    private final static int PRODUCT_PAGE_SIZE = 50;
    private final ProductRepository productRepository;

    private final QuantityTypesRepository quantityTypesRepository;

    public List<Product> findAllProds(int page) {
        PageRequest pageRequest = PageRequest.of(page, PRODUCT_PAGE_SIZE, Sort.by("productDesc.displayName").ascending());
        return productRepository.findAll(pageRequest).getContent();
    }

    public Product saveProduct(Product product) {
        boolean exists = productRepository.existsById(product.getArt());

        //TODO add quantityType validation and extract it
        if (exists) {
            log.info("Product with art {} already exists, skipping.", product.getArt());
            throw new IllegalArgumentException("Product with art " + product.getArt() + " already exists");
        }

        Product saved = productRepository.save(product);
        log.info("Product with art {} saved successfully",saved.getArt());
        return saved;
    }

    //TODO think of optimisation ways. maybe butch request is suitable
    @Transactional
    public void reserveProducts(Map<String, BigDecimal> artsWithQuantity, String orderId) throws ReserveException {

        log.info("Start processing order {} with ART:QUANTITY map : {}",orderId,artsWithQuantity);

        log.info("Checking products existence for order {}",orderId);
        Set<Product> allById = new HashSet<>(productRepository.findAllById(artsWithQuantity.keySet()));
        if (allById.size()!= artsWithQuantity.size()) {
            Set<String> notFound = new HashSet<>(artsWithQuantity.keySet());
            notFound.removeAll(allById.stream().map(Product::getArt).collect(Collectors.toSet()));
            log.info("Found not existing arts for order {}. Exit reservation. Not found arts list: {}",orderId,notFound);
            throw new ProductsNotFoundException(notFound);
        }

        log.info("Checking quantityTypes for order {}",orderId);
        Map<ProductQuantityType, Boolean> quantities = quantityTypesRepository.findAll().stream().collect(Collectors.toMap(QuantityTypes::getType, QuantityTypes::isIntegerOnly));
        Map<Product, BigDecimal> prodsWithQuantity = allById.stream().collect(Collectors.toMap(product -> product, product -> artsWithQuantity.get(product.getArt())));
        Set<String> prodsWithIncorrectQuantity = prodsWithQuantity.entrySet().stream().filter(entry -> {
            Boolean intOnly = quantities.getOrDefault(entry.getKey().getQuantityType(), Boolean.TRUE);
            return intOnly && entry.getValue().stripTrailingZeros().scale() > 0;
        }).map(entry -> entry.getKey().getArt()).collect(Collectors.toSet());
        if (!prodsWithIncorrectQuantity.isEmpty()) {
            log.info("Found incorrect quantityTypes for order {}. Products with incorrect given quantities: {}", orderId, prodsWithIncorrectQuantity);
            throw new IncorrectQuantityTypesException(prodsWithIncorrectQuantity);
        }

        log.info("Reserving products for order {}",orderId);
        List<String> unavailableArts = new LinkedList<>();
        artsWithQuantity
                .forEach((art, quantity) -> {
            if (productRepository.reserve(art, quantity) == 0) {
                unavailableArts.add(art);
            }
        });

        if (!unavailableArts.isEmpty()) {
            throw new NotEnoughProductsException(unavailableArts);
        }
        log.info("Products for order {} have been successfully reserved! Product map {}", orderId,artsWithQuantity);
    }
}
