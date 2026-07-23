package com.example.bankcards.dto;

import com.example.bankcards.entity.Role;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Ответ после аутентификации")
public record AuthResponse(
        @Schema(description = "JWT токен", example = "eyJhbGciOiJIUzI1NiIs...")
        String accessToken,

        @Schema(description = "Тип токена", example = "Bearer")
        String tokenType,

        @Schema(description = "Имя пользователя", example = "john_doe")
        String username,

        @Schema(description = "Роль пользователя", example = "USER")
        Role role,

        @Schema(description = "ID пользователя", example = "1")
        Long userId
) { }