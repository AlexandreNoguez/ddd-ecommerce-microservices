package com.storefront.domain.model;

import java.util.UUID;

public record OrderItem(UUID productId, int quantity) {
    public OrderItem {
        if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
    }
}
