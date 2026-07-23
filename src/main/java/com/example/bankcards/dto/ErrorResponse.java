package com.example.bankcards.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Ответ об ошибке")
public record ErrorResponse(
        @Schema(description = "Время ошибки", example = "2024-01-15T10:30:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP статус", example = "404")
        int status,

        @Schema(description = "Название ошибки", example = "Not Found")
        String error,

        @Schema(description = "Сообщение об ошибке", example = "User not found with id: 5")
        String message,

        @Schema(description = "Путь запроса", example = "/api/admin/users/5")
        String path,

        @Schema(description = "Детали ошибки (для валидации)")
        Map<String, String> details
) {
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(
                LocalDateTime.now(),
                status,
                error,
                message,
                path,
                null
        );
    }

    public static ErrorResponse of(int status, String error, String message, String path, Map<String, String> details) {
        return new ErrorResponse(
                LocalDateTime.now(),
                status,
                error,
                message,
                path,
                details
        );
    }
}