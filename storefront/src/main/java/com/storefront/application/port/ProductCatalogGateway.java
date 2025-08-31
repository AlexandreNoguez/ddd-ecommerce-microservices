package com.storefront.application.port;

import java.math.BigDecimal;
import java.util.UUID;

public interface ProductCatalogGateway {
    record ProductDto(UUID id, String sku, String name, BigDecimal price, int quantity) {}
    ProductDto getById(UUID id);
}
