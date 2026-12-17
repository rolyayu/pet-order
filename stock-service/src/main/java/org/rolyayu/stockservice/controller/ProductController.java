package org.rolyayu.stockservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.rolyayu.stockservice.domain.Product;
import org.rolyayu.stockservice.dto.AlterProductDto;
import org.rolyayu.stockservice.mapper.ProductMapper;
import org.rolyayu.stockservice.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductMapper mapper;

    private final ProductService service;

    @PostMapping
    public void createProd(@RequestBody AlterProductDto dto) {
        log.info("product from dto {}", mapper.mapDtoToProduct(dto));
        service.saveProduct(mapper.mapDtoToProduct(dto));
    }

    @GetMapping("/page/{page}")
    public List<Product> getAllProds(@PathVariable int page) {
        return service.findAllProds(page);
    }
}
