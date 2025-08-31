package com.storefront.infrastructure.persistence;

import com.storefront.domain.event.ProductView;
import com.storefront.domain.repository.ProductViewRepository;
import com.storefront.infrastructure.persistence.entity.ProductViewEntity;
import com.storefront.infrastructure.persistence.jpa.ProductViewJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class ProductViewRepositoryImpl implements ProductViewRepository {

    private final ProductViewJpaRepository jpa;

    public ProductViewRepositoryImpl(ProductViewJpaRepository jpa) { this.jpa = jpa; }

    @Override
    public ProductView upsert(ProductView view) {
        var e = jpa.findByProductId(view.productId()).orElseGet(ProductViewEntity::new);
        e.setProductId(view.productId());
        e.setSku(view.sku());
        e.setQuantity(view.quantity());
        e.setUpdatedAt(view.updatedAt());
        jpa.save(e);
        return view;
    }

    @Override
    public List<ProductView> findAll() {
        return jpa.findAll().stream()
                .map(x -> new ProductView(x.getProductId(), x.getSku(), x.getQuantity(), x.getUpdatedAt()))
                .toList();
    }

    @Override
    public ProductView findByProductId(UUID id) {
        var x = jpa.findByProductId(id).orElseThrow();
        return new ProductView(x.getProductId(), x.getSku(), x.getQuantity(), x.getUpdatedAt());
    }
}
