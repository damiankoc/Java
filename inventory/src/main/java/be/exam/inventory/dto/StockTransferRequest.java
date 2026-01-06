package be.exam.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockTransferRequest(
        @NotNull(message = "productId is required")
        Long productId,

        @NotNull(message = "fromWarehouseId is required")
        Long fromWarehouseId,

        @NotNull(message = "toWarehouseId is required")
        Long toWarehouseId,

        @Positive(message = "quantity must be > 0")
        int quantity
) {}
