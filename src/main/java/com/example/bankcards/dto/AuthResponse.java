package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;

public record AuthResponse(
        String accessToken,
        String tokenType,
        String username,
        Role role,
        Long userId
) {
}
