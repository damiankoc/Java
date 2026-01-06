package be.exam.inventory.dto;

import java.time.LocalDateTime;

public record StockMovementResponse(
        Long id,
        String type,
        int quantity,
        LocalDateTime createdAt,
        Long productId,
        Long fromWarehouseId,
        Long toWarehouseId
) {}
