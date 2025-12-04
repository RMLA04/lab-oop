package com.example.shop.service;

import com.example.shop.repository.InMemoryProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final InMemoryProductRepository productRepository;

    public ProductService(InMemoryProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String getProductName(Long id) {
        return productRepository.findNameById(id);
    }
}