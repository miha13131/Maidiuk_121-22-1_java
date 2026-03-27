package com.example.application.dto;

public record ExternalTodoDto(
        Long userId,
        Long id,
        String title,
        boolean completed
) {
}
