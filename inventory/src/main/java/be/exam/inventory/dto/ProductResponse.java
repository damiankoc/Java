package be.exam.inventory.dto;

public record ProductResponse(
        Long id,
        String name,
        String sku
) {}
