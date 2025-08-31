package com.storefront.domain.model;

import java.time.OffsetDateTime;
import java.util.*;

public class Order {
    private UUID id;
    private OffsetDateTime createdAt;
    private List<OrderItem> items = new ArrayList<>();

    public static Order create(List<OrderItem> items) {
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Empty order");
        Order o = new Order();
        o.id = UUID.randomUUID();
        o.createdAt = OffsetDateTime.now();
        o.items.addAll(items);
        return o;
    }

    public UUID getId() { return id; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
}
