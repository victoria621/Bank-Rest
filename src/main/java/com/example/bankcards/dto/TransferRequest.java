package com.example.bankcards.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record TransferRequest(

        @NotNull
        Long fromCardId,

        @NotNull
        Long toCardId,

        @NotNull
        @Positive
        BigDecimal amount,

        @Size(max = 255)
        String description
) {
}
