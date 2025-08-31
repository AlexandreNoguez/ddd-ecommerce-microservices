package com.storefront.domain.event;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductView(UUID productId, String sku, int quantity, OffsetDateTime updatedAt) {}
