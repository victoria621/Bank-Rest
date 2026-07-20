package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;

import java.time.LocalDateTime;

public record UserResponse(
        Long userId,
        String username,
        String email,
        String fullName,
        Role role,
        boolean isActive,
        LocalDateTime createdAt
) {
}
