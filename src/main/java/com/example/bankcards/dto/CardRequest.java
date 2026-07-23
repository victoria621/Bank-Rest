package com.example.bankcards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Запрос на создание карты")
public record CardRequest(
        @Schema(description = "Имя владельца карты", example = "John Doe")
        @NotBlank
        @Pattern(regexp = "^[A-Za-z ]+$")
        String name,

        @Schema(description = "ID пользователя (только для ADMIN)", example = "1")
        @NotNull
        Long userId
) {


}
