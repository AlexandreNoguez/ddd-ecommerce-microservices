package com.storefront.application.service;

import com.storefront.application.command.CreateOrderCommand;
import com.storefront.application.port.ProductCatalogGateway;
import com.storefront.application.port.StockCommandGateway;
import com.storefront.domain.model.Order;
import com.storefront.domain.model.OrderItem;
import com.storefront.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final ProductCatalogGateway catalog;
    private final StockCommandGateway stock;

    public OrderService(OrderRepository orders, ProductCatalogGateway catalog, StockCommandGateway stock) {
        this.orders = orders;
        this.catalog = catalog;
        this.stock = stock;
    }

    @Transactional
    public Order create(CreateOrderCommand cmd) {
        // 1) validate stock in warehouse
        cmd.items().forEach(i -> {
            var p = catalog.getById(i.productId());
            if (p.quantity() < i.quantity()) {
                throw new IllegalArgumentException("Insufficient stock for " + p.sku());
            }
        });

        // 2) persist order locally
        var items = cmd.items().stream()
                .map(i -> new OrderItem(i.productId(), i.quantity()))
                .collect(Collectors.toList());
        var order = Order.create(items);
        orders.save(order);

        // 3) call warehouse to deduct stock (synchronous)
        cmd.items().forEach(i -> stock.applyDelta(i.productId(), -i.quantity()));

        return order;
    }
}
