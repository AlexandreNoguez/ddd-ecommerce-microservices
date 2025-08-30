package com.dio.warehouse.infrastructure.persistence;

import com.dio.warehouse.domain.model.Product;
import com.dio.warehouse.domain.repository.ProductRepository;
import com.dio.warehouse.infrastructure.persistence.entity.ProductEntity;
import com.dio.warehouse.infrastructure.persistence.jpa.ProductJpaRepository;
import com.dio.warehouse.infrastructure.persistence.mapper.ProductMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository jpa;

    public ProductRepositoryImpl(ProductJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Product save(Product product) {
        ProductEntity saved = jpa.save(ProductMapper.toEntity(product));
        return ProductMapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpa.findById(id).map(ProductMapper::toDomain);
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return jpa.findBySku(sku).map(ProductMapper::toDomain);
    }

    @Override
    public List<Product> searchByName(String name) {
        return jpa.findByNameContainingIgnoreCase(name)
                .stream().map(ProductMapper::toDomain).toList();
    }
}
