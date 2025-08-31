package com.warehouse.presentation.controller;

import com.warehouse.application.command.CreateProductCommand;
import com.warehouse.application.command.UpdateStockCommand;
import com.warehouse.application.service.ProductCommandService;
import com.warehouse.application.service.ProductQueryService;
import com.warehouse.presentation.dto.CreateProductRequest;
import com.warehouse.presentation.dto.ProductResponse;
import com.warehouse.presentation.dto.UpdateStockRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductCommandService command;
    private final ProductQueryService query;

    public ProductController(ProductCommandService command, ProductQueryService query) {
        this.command = command;
        this.query = query;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest req) {
        var created = command.create(new CreateProductCommand(
                req.sku(), req.name(), req.description(), req.price(), req.quantity()
        ));
        return ResponseEntity.created(URI.create("/products/" + created.getId()))
                .body(ProductResponse.from(created));
    }

    @PatchMapping("/{id}/stock")
    public ProductResponse updateStock(@PathVariable UUID id, @Valid @RequestBody UpdateStockRequest req) {
        var updated = command.updateStock(new UpdateStockCommand(id, req.delta()));
        return ProductResponse.from(updated);
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable UUID id) {
        return ProductResponse.from(query.getById(id));
    }

    @GetMapping
    public List<ProductResponse> search(@RequestParam(required = false) String name) {
        return query.searchByName(name).stream().map(ProductResponse::from).toList();
    }
}
