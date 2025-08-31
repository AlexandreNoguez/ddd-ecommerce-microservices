package com.storefront.application.command;

import java.util.List;
import java.util.UUID;

public record CreateOrderCommand(List<Item> items) {
    public record Item(UUID productId, int quantity) {}
}
