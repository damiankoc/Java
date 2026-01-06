package be.exam.helpdesk.dto;

import be.exam.helpdesk.entity.enums.UserRole;

public record UserResponse(
        Long id,
        String name,
        String email,
        UserRole role
) {}
