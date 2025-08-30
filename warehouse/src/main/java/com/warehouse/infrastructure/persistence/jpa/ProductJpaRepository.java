package com.dio.warehouse.infrastructure.persistence.jpa;

import com.dio.warehouse.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, UUID> {
    Optional<ProductEntity> findBySku(String sku);
    List<ProductEntity> findByNameContainingIgnoreCase(String name);
}
