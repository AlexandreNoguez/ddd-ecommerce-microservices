package com.storefront.infrastructure.persistence;

import com.storefront.domain.model.Order;
import com.storefront.domain.repository.OrderRepository;
import com.storefront.infrastructure.persistence.jpa.OrderJpaRepository;
import com.storefront.infrastructure.persistence.mapper.OrderMapper;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final OrderJpaRepository jpa;

    public OrderRepositoryImpl(OrderJpaRepository jpa) { this.jpa = jpa; }

    @Override
    public Order save(Order order) {
        jpa.save(OrderMapper.toEntity(order));
        return order;
    }

    @Override
    public Order get(UUID id) {
        var e = jpa.findById(id).orElseThrow();
        // simple reconstruction (for this challenge we can return minimal info)
        return Order.create(
                e.getItems().stream().map(i -> new com.storefront.domain.model.OrderItem(i.getProductId(), i.getQuantity())).toList()
        );
    }
}
