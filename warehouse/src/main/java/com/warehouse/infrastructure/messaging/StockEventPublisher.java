package com.dio.warehouse.infrastructure.messaging;

import com.dio.warehouse.domain.event.StockUpdatedEvent;
import com.dio.warehouse.infrastructure.config.RabbitConfig;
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
                RabbitConfig.EXCHANGE_STOCK,
                RabbitConfig.ROUTING_STOCK_UPDATED,
                event
        );
    }
}
