package com.example.application.dto;

import com.example.application.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TaskDto(
        Long id,
        @NotBlank(message = "Task title is required") String title,
        String details,
        @NotNull(message = "Task status is required") TaskStatus status,
        Long externalReferenceId,
        @NotNull(message = "Project id is required") Long projectId
) {
}
