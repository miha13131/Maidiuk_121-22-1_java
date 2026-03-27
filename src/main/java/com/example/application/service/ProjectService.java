package com.example.application.service;

import com.example.application.dto.ProjectDto;

import java.util.List;

public interface ProjectService {
    ProjectDto create(ProjectDto projectDto);
    List<ProjectDto> getAll();
    List<ProjectDto> getByOwnerId(Long ownerId);
    ProjectDto getById(Long id);
    ProjectDto update(Long id, ProjectDto projectDto);
    void delete(Long id);
}
