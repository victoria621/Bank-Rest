package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Ответ с данными пользователя")
public record UserResponse(
        @Schema(description = "ID пользователя", example = "1")
        Long userId,

        @Schema(description = "Имя пользователя", example = "john_doe")
        String username,

        @Schema(description = "Email", example = "john@mail.com")
        String email,

        @Schema(description = "Полное имя", example = "John Doe")
        String fullName,

        @Schema(description = "Роль", example = "USER")
        Role role,

        @Schema(description = "Активен ли пользователь", example = "true")
        boolean isActive,

        @Schema(description = "Дата создания", example = "2024-01-15T10:30:00")
        LocalDateTime createdAt
) { }