package be.exam.helpdesk.dto;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        String body,
        Long authorId,
        LocalDateTime createdAt
) {}
