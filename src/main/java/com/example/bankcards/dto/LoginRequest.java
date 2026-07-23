package com.example.bankcards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос на вход")
public record LoginRequest(
        @Schema(description = "Имя пользователя", example = "john_doe")
        @NotBlank(message = "Username is required")
        String username,

        @Schema(description = "Пароль", example = "password123")
        @NotBlank(message = "Password is required")
        String password
) { }