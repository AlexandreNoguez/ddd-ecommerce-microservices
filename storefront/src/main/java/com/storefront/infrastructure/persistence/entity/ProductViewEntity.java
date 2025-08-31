package com.storefront.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "product_view", indexes = @Index(name="uk_product_view_product", columnList="productId", unique = true))
public class ProductViewEntity {
    @Id @GeneratedValue
    private Long id;

    @Column(columnDefinition = "uuid", nullable = false)
    private UUID productId;

    @Column(nullable = false, length = 64)
    private String sku;

    private int quantity;
    private OffsetDateTime updatedAt;

    // getters/setters
    public Long getId() { return id; }
    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
