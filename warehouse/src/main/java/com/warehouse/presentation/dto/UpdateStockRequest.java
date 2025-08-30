package com.dio.warehouse.presentation.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateStockRequest(@NotNull Integer delta) {}
