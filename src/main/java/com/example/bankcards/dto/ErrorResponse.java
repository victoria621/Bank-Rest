package com.example.bankcards.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        String message,
        int statusCode,
        String error,
        String path,
        LocalDateTime timestamp
) {
}
