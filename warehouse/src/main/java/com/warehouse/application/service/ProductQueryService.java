package com.warehouse.application.service;

import com.warehouse.domain.model.Product;
import com.warehouse.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductQueryService {

    private final ProductRepository repository;

    public ProductQueryService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product getById(UUID id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    public List<Product> searchByName(String name) {
        return repository.searchByName(name == null ? "" : name);
    }
}
