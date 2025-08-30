package com.dio.warehouse.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public class Product {
    private UUID id;
    private String sku;             // business identity
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private ProductStatus status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    // Factory for new product
    public static Product create(String sku, String name, String description, BigDecimal price, int quantity) {
        Product p = new Product();
        p.id = UUID.randomUUID();
        p.sku = Objects.requireNonNull(sku);
        p.name = Objects.requireNonNull(name);
        p.description = description;
        p.price = Objects.requireNonNull(price);
        p.quantity = Math.max(0, quantity);
        p.status = ProductStatus.ACTIVE;
        p.createdAt = OffsetDateTime.now();
        p.updatedAt = p.createdAt;
        return p;
    }

    // Domain behavior to update stock (delta can be positive or negative)
    public void applyStockDelta(int delta) {
        int newQty = this.quantity + delta;
        if (newQty < 0) throw new IllegalArgumentException("Insufficient stock");
        this.quantity = newQty;
        this.updatedAt = OffsetDateTime.now();
    }

    // Domain behavior to change price
    public void changePrice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.signum() < 0) throw new IllegalArgumentException("Invalid price");
        this.price = newPrice;
        this.updatedAt = OffsetDateTime.now();
    }

    // getters (setters only if you really need)
    public UUID getId() { return id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public ProductStatus getStatus() { return status; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
}
