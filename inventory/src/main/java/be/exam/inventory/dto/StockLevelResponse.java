package be.exam.inventory.dto;

public record StockLevelResponse(
        Long productId,
        Long warehouseId,
        int currentStock
) {}
