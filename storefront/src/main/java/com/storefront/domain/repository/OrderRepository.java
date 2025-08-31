package com.storefront.domain.repository;

import com.storefront.domain.model.Order;
import java.util.UUID;

public interface OrderRepository {
    Order save(Order order);
    Order get(UUID id);
}
