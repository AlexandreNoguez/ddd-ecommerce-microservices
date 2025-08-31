package com.storefront.infrastructure.persistence.jpa;

import com.storefront.infrastructure.persistence.entity.ProductViewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductViewJpaRepository extends JpaRepository<ProductViewEntity, Long> {
    Optional<ProductViewEntity> findByProductId(java.util.UUID productId);
}
