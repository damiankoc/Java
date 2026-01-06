package be.exam.inventory.dto;

import jakarta.validation.constraints.NotBlank;

public record WarehouseCreateRequest(
        @NotBlank(message = "name is required")
        String name
) {}
