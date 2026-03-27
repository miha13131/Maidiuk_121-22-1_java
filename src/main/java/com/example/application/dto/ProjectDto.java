package com.example.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProjectDto(
        Long id,
        @NotBlank(message = "Project name is required") String name,
        @NotBlank(message = "Domain is required") String domain,
        @NotNull(message = "Owner id is required") Long ownerId
) {
}
