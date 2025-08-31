package com.storefront.presentation.controller;

import com.storefront.application.command.CreateOrderCommand;
import com.storefront.application.service.OrderService;
import com.storefront.presentation.dto.CreateOrderRequest;
import com.storefront.presentation.dto.OrderResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest req) {
        var cmd = new CreateOrderCommand(
                req.items().stream().map(i -> new CreateOrderCommand.Item(i.productId(), i.quantity())).toList()
        );
        var order = service.create(cmd);
        return ResponseEntity.created(URI.create("/orders/" + order.getId()))
                .body(OrderResponse.from(order));
    }
}
