package com.example.application.mapper;

import com.example.application.dto.ProjectDto;
import com.example.application.entity.Project;

public final class ProjectMapper {

    private ProjectMapper() {
    }

    public static ProjectDto toDto(Project project) {
        return new ProjectDto(project.getId(), project.getName(), project.getDomain(), project.getOwner().getId());
    }
}
