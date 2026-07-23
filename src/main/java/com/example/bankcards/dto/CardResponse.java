package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Ответ с данными карты")
public record CardResponse(
        @Schema(description = "ID карты", example = "1")
        Long cardId,

        @Schema(description = "Номер карты (маскированный)", example = "**** **** **** 3456")
        String number,

        @Schema(description = "Имя владельца", example = "John Doe")
        String name,

        @Schema(description = "Срок действия", example = "2026-12-31")
        LocalDate expiration,

        @Schema(description = "Статус карты", example = "ACTIVE")
        CardStatus status,

        @Schema(description = "Баланс", example = "1000.50")
        BigDecimal balance
) { }