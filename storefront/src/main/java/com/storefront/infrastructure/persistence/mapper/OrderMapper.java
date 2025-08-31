package com.storefront.infrastructure.persistence.mapper;

import com.storefront.domain.model.Order;
import com.storefront.domain.model.OrderItem;
import com.storefront.infrastructure.persistence.entity.OrderEntity;
import com.storefront.infrastructure.persistence.entity.OrderItemEntity;

public final class OrderMapper {
    private OrderMapper(){}

    public static OrderEntity toEntity(Order d) {
        OrderEntity e = new OrderEntity();
        e.setId(d.getId());
        e.setCreatedAt(d.getCreatedAt());
        d.getItems().forEach(it -> {
            OrderItemEntity ie = new OrderItemEntity();
            ie.setProductId(it.productId());
            ie.setQuantity(it.quantity());
            ie.setOrder(e);
            e.getItems().add(ie);
        });
        return e;
    }
}
