package com.dio.warehouse.presentation.dto;

import com.dio.warehouse.domain.model.Product;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductResponse(
        UUID id, String sku, String name, String description,
        BigDecimal price, int quantity, OffsetDateTime createdAt, OffsetDateTime updatedAt
) {
    public static ProductResponse from(Product p) {
        return new ProductResponse(p.getId(), p.getSku(), p.getName(), p.getDescription(),
                p.getPrice(), p.getQuantity(), p.getCreatedAt(), p.getUpdatedAt());
    }
}
