package com.dio.warehouse.application.command;

import java.math.BigDecimal;

public record CreateProductCommand(String sku, String name, String description, BigDecimal price, int quantity) {}
