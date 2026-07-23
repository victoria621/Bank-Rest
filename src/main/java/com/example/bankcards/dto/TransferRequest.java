package com.example.bankcards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Запрос на перевод между картами")
public record TransferRequest(
        @Schema(description = "ID карты отправителя", example = "1")
        @NotNull(message = "From card ID is required")
        Long fromCardId,

        @Schema(description = "ID карты получателя", example = "2")
        @NotNull(message = "To card ID is required")
        Long toCardId,

        @Schema(description = "Сумма перевода", example = "100.50")
        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive")
        BigDecimal amount,

        @Schema(description = "Описание перевода", example = "Оплата за ужин")
        @Size(max = 255, message = "Description too long")
        String description
) { }