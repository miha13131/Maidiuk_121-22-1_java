package com.example.application.service;

import com.example.application.dto.TaskDto;

import java.util.List;

public interface TaskService {
    TaskDto create(TaskDto taskDto);
    List<TaskDto> getAll();
    List<TaskDto> getByProjectId(Long projectId);
    TaskDto getById(Long id);
    TaskDto update(Long id, TaskDto taskDto);
    void delete(Long id);
}
