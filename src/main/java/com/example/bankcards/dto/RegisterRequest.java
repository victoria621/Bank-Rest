package com.example.bankcards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Запрос на регистрацию")
public record RegisterRequest(
        @Schema(description = "Имя пользователя", example = "john_doe")
        @NotBlank
        String username,

        @Schema(description = "Пароль", example = "password123")
        @NotBlank
        @Size(min = 6)
        String password,

        @Schema(description = "Email", example = "john@mail.com")
        @Email
        @NotBlank
        String email,

        @Schema(description = "Полное имя", example = "John Doe")
        @NotBlank
        @Pattern(regexp = "^[A-Za-z ]+$")
        String fullName
) {
}
