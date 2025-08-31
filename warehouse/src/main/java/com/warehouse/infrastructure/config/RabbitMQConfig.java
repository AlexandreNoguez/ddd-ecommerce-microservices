package com.warehouse.infrastructure.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String STOCK_EVENTS_EXCHANGE = "stock.events";
    public static final String EXCHANGE_STOCK = null;
    public static final String ROUTING_STOCK_UPDATED = null;

    @Bean
    public TopicExchange stockEventsExchange() {
        return new TopicExchange(STOCK_EVENTS_EXCHANGE);
    }
}
