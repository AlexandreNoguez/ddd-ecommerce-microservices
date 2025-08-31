package com.storefront.domain.repository;

import com.storefront.domain.event.ProductView;
import java.util.List;
import java.util.UUID;

public interface ProductViewRepository {
    ProductView upsert(ProductView view);
    List<ProductView> findAll();
    ProductView findByProductId(UUID id);
}
