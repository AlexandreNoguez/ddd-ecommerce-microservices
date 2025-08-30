package com.dio.warehouse.application.service;

import com.dio.warehouse.application.command.CreateProductCommand;
import com.dio.warehouse.application.command.UpdateStockCommand;
import com.dio.warehouse.domain.event.StockUpdatedEvent;
import com.dio.warehouse.domain.model.Product;
import com.dio.warehouse.domain.repository.ProductRepository;
import com.dio.warehouse.infrastructure.messaging.StockEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class ProductCommandService {

    private final ProductRepository repository;
    private final StockEventPublisher publisher;

    public ProductCommandService(ProductRepository repository, StockEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @Transactional
    public Product create(CreateProductCommand cmd) {
        repository.findBySku(cmd.sku()).ifPresent(p -> {
            throw new IllegalArgumentException("SKU already exists");
        });
        Product product = Product.create(cmd.sku(), cmd.name(), cmd.description(), cmd.price(), cmd.quantity());
        return repository.save(product);
    }

    @Transactional
    public Product updateStock(UpdateStockCommand cmd) {
        Product product = repository.findById(cmd.productId())
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        product.applyStockDelta(cmd.delta());
        Product saved = repository.save(product);

        // publish domain event
        publisher.publish(new StockUpdatedEvent(
                saved.getId(), saved.getSku(), saved.getQuantity(), OffsetDateTime.now()
        ));

        return saved;
    }
}
