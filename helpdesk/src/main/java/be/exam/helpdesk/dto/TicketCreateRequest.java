package be.exam.helpdesk.dto;

import be.exam.helpdesk.entity.enums.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TicketCreateRequest(
        @NotBlank String title,
        String description,
        @NotNull TicketPriority priority,
        @NotNull Long creatorId
) {}
