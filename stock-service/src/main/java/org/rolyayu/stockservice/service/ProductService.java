package org.rolyayu.stockservice.service;

import lombok.RequiredArgsConstructor;
import org.rolyayu.stockservice.domain.Product;
import org.rolyayu.stockservice.repo.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public Product saveProduct(Product product) {
        boolean exists = repository.existsById(product.getArt());
        if (exists) {
            throw new IllegalArgumentException("Product with art " + product.getArt() + " already exists");
        }

        return repository.save(product);
    }
}
