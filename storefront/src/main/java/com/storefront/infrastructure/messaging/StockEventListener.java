package com.storefront.infrastructure.messaging;

import com.storefront.domain.event.ProductView;
import com.storefront.domain.repository.ProductViewRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.UUID;

@Component
public class StockEventListener {

    private final ProductViewRepository repo;

    public StockEventListener(ProductViewRepository repo) { this.repo = repo; }

    // Keep local projection up-to-date
    public record StockUpdatedEvent(UUID productId, String sku, int newQuantity, OffsetDateTime occurredAt) {}

    @RabbitListener(queues = RabbitConfig.QUEUE_STOCK_UPDATED)
    public void onMessage(StockUpdatedEvent evt) {
        repo.upsert(new ProductView(evt.productId(), evt.sku(), evt.newQuantity(), evt.occurredAt()));
    }
}
