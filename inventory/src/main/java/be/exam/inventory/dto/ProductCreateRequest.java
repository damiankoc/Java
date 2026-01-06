package be.exam.inventory.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductCreateRequest(
        @NotBlank(message = "name is required")
        String name,

        @NotBlank(message = "sku is required")
        String sku
) {}
