package com.example.application.mapper;

import com.example.application.dto.TaskDto;
import com.example.application.entity.Task;

public final class TaskMapper {

    private TaskMapper() {
    }

    public static TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDetails(),
                task.getStatus(),
                task.getExternalReferenceId(),
                task.getProject().getId()
        );
    }
}
