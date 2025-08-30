package com.dio.warehouse.domain.event;

import java.time.OffsetDateTime;
import java.util.UUID;

// Domain event describing an updated stock
public record StockUpdatedEvent(UUID productId, String sku, int newQuantity, OffsetDateTime occurredAt) {}
