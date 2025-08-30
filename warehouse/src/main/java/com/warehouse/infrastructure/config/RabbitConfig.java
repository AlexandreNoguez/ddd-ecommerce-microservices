package com.dio.warehouse.infrastructure.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Declares exchange, queue and binding for stock events.
 */
@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_STOCK = "stock.events";
    public static final String ROUTING_STOCK_UPDATED = "stock.updated";
    public static final String QUEUE_STOCK_UPDATED = "q.stock.updated";

    @Bean
    public TopicExchange stockExchange() {
        return new TopicExchange(EXCHANGE_STOCK, true, false);
    }

    @Bean
    public Queue stockUpdatedQueue() {
        return QueueBuilder.durable(QUEUE_STOCK_UPDATED).build();
    }

    @Bean
    public Binding stockUpdatedBinding(TopicExchange stockExchange, Queue stockUpdatedQueue) {
        return BindingBuilder.bind(stockUpdatedQueue).to(stockExchange).with(ROUTING_STOCK_UPDATED);
    }
}
