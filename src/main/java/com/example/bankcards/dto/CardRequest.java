package com.example.bankcards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CardRequest(
        @NotBlank
        @Pattern(regexp = "^[A-Za-z ]+$")
        String name,
        @NotNull
        Long userId
) {


}
