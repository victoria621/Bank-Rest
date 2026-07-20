package com.example.bankcards.dto;

import com.example.bankcards.entity.TransferStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferResponse(
        Long id,
        String fromCardNumber,
        String toCardNumber,
        BigDecimal amount,
        LocalDateTime transferDate,
        TransferStatus status,
        String description
) {
}
