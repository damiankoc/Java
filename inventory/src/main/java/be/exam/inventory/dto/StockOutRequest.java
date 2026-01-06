package be.exam.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockOutRequest(
        @NotNull(message = "productId is required")
        Long productId,

        @NotNull(message = "warehouseId is required")
        Long warehouseId,

        @Positive(message = "quantity must be > 0")
        int quantity
) {}
