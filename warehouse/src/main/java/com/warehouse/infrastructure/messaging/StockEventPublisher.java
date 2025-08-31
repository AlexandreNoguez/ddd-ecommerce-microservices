package com.warehouse.infrastructure.messaging;

import com.warehouse.domain.event.StockUpdatedEvent;
import com.warehouse.infrastructure.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Publishes stock updated events to RabbitMQ.
 */
@Component
public class StockEventPublisher {

    private final RabbitTemplate template;

    public StockEventPublisher(RabbitTemplate template) {
        this.template = template;
    }

    public void publish(StockUpdatedEvent event) {
        template.convertAndSend(
                RabbitMQConfig.EXCHANGE_STOCK,
                RabbitMQConfig.ROUTING_STOCK_UPDATED,
                event
        );
    }
}
