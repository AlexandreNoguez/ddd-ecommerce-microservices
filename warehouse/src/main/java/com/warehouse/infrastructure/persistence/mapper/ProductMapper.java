package com.dio.warehouse.infrastructure.persistence.mapper;

import com.dio.warehouse.domain.model.Product;
import com.dio.warehouse.infrastructure.persistence.entity.ProductEntity;

public final class ProductMapper {
    private ProductMapper() {}

    public static ProductEntity toEntity(Product d) {
        ProductEntity e = new ProductEntity();
        e.setId(d.getId());
        e.setSku(d.getSku());
        e.setName(d.getName());
        e.setDescription(d.getDescription());
        e.setPrice(d.getPrice());
        e.setQuantity(d.getQuantity());
        e.setStatus(d.getStatus());
        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }

    public static Product toDomain(ProductEntity e) {
        // We reconstruct a domain object via the factory + mutations
        Product p = Product.create(e.getSku(), e.getName(), e.getDescription(), e.getPrice(), e.getQuantity());
        // override auto-generated fields to preserve DB state
        try {
            var idField = Product.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(p, e.getId());
            var createdField = Product.class.getDeclaredField("createdAt");
            createdField.setAccessible(true);
            createdField.set(p, e.getCreatedAt());
            var updatedField = Product.class.getDeclaredField("updatedAt");
            updatedField.setAccessible(true);
            updatedField.set(p, e.getUpdatedAt());
        } catch (ReflectiveOperationException ignore) { }
        return p;
    }
}
