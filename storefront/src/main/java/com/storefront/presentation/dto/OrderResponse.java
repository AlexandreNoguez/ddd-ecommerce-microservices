package com.storefront.presentation.dto;

import com.storefront.domain.model.Order;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id, OffsetDateTime createdAt, List<Item> items) {
    public record Item(UUID productId, int quantity) {}

    public static OrderResponse from(Order o) {
        return new OrderResponse(
                o.getId(),
                o.getCreatedAt(),
                o.getItems().stream().map(i -> new Item(i.productId(), i.quantity())).toList()
        );
    }
}
