package com.example.bankcards.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank
        String username,

        @NotBlank
        @Size(min = 6)
        String password,

        @Email
        @NotBlank
        String email,

        @NotBlank
        @Pattern(regexp = "^[A-Za-z ]+$")
        String fullName
) {
}
