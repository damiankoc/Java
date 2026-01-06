package be.exam.helpdesk.dto;

import be.exam.helpdesk.entity.enums.TicketPriority;
import be.exam.helpdesk.entity.enums.TicketStatus;

import java.time.LocalDateTime;

public record TicketResponse(
        Long id,
        String title,
        String description,
        TicketPriority priority,
        TicketStatus status,
        Long creatorId,
        Long assigneeId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
