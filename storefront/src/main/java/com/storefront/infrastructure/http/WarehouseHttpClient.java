package com.storefront.infrastructure.http;

import com.storefront.application.port.ProductCatalogGateway;
import com.storefront.application.port.StockCommandGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.UUID;

@Component
public class WarehouseHttpClient implements ProductCatalogGateway, StockCommandGateway {

    private final RestClient client;

    public WarehouseHttpClient(@Value("${warehouse.base-url}") String baseUrl) {
        this.client = RestClient.builder().baseUrl(baseUrl).build();
    }

    record ProductResponse(UUID id, String sku, String name, String description,
                           java.math.BigDecimal price, int quantity) {}

    @Override
    public ProductCatalogGateway.ProductDto getById(UUID id) {
        var p = client.get().uri("/products/{id}", id)
                .retrieve().body(ProductResponse.class);
        if (p == null) throw new IllegalStateException("Warehouse returned null");
        return new ProductCatalogGateway.ProductDto(p.id(), p.sku(), p.name(), p.price(), p.quantity());
    }

    @Override
    public void applyDelta(UUID productId, int delta) {
        client.patch().uri("/products/{id}/stock", productId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("delta", delta))
                .retrieve()
                .toBodilessEntity();
    }
}
