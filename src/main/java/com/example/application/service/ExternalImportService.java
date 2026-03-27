package com.example.application.service;

import com.example.application.dto.TaskDto;

import java.util.List;

public interface ExternalImportService {
    List<TaskDto> importTodosToProject(Long projectId, int limit);
}
