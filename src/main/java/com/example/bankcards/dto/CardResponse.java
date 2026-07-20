package com.example.bankcards.dto;

import com.example.bankcards.entity.CardStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CardResponse(
        Long cardId,
        String number,
        String name,
        LocalDate expiration,
        CardStatus status,
        BigDecimal balance

) {
}
