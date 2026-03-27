package com.example.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDto(
        Long id,
        @NotBlank(message = "Full name is required") String fullName,
        @Email(message = "Email should be valid") @NotBlank(message = "Email is required") String email
) {
}
