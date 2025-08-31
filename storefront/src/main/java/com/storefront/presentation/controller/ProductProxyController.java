package com.storefront.presentation.controller;

import com.storefront.application.port.ProductCatalogGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/products-proxy")
public class ProductProxyController {

    private final ProductCatalogGateway catalog;
    public ProductProxyController(ProductCatalogGateway catalog) { this.catalog = catalog; }

    @GetMapping("/{id}")
    public ProductCatalogGateway.ProductDto get(@PathVariable UUID id) { return catalog.getById(id); }
}
