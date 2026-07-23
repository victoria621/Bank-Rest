package com.example.bankcards.dto;

import com.example.bankcards.entity.TransferStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Ответ о переводе")
public record TransferResponse(
        @Schema(description = "ID перевода", example = "1")
        Long id,

        @Schema(description = "Номер карты отправителя (маскированный)", example = "**** **** **** 1234")
        String fromCardNumber,

        @Schema(description = "Номер карты получателя (маскированный)", example = "**** **** **** 5678")
        String toCardNumber,

        @Schema(description = "Сумма перевода", example = "100.50")
        BigDecimal amount,

        @Schema(description = "Дата перевода", example = "2024-01-15T14:30:00")
        LocalDateTime transferDate,

        @Schema(description = "Статус перевода", example = "SUCCESS")
        TransferStatus status,

        @Schema(description = "Описание", example = "Оплата за ужин")
        String description
) { }