package com.example.application.service.impl;

import com.example.application.dto.ProjectDto;
import com.example.application.entity.AppUser;
import com.example.application.entity.Project;
import com.example.application.exception.NotFoundException;
import com.example.application.mapper.ProjectMapper;
import com.example.application.repository.ProjectRepository;
import com.example.application.repository.UserRepository;
import com.example.application.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ProjectDto create(ProjectDto projectDto) {
        AppUser owner = userRepository.findById(projectDto.ownerId())
                .orElseThrow(() -> new NotFoundException("Owner not found: " + projectDto.ownerId()));

        Project project = new Project();
        project.setName(projectDto.name());
        project.setDomain(projectDto.domain());
        project.setOwner(owner);

        return ProjectMapper.toDto(projectRepository.save(project));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> getAll() {
        return projectRepository.findAll().stream().map(ProjectMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectDto> getByOwnerId(Long ownerId) {
        return projectRepository.findByOwnerId(ownerId).stream().map(ProjectMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectDto getById(Long id) {
        return projectRepository.findById(id).map(ProjectMapper::toDto)
                .orElseThrow(() -> new NotFoundException("Project not found: " + id));
    }

    @Override
    public ProjectDto update(Long id, ProjectDto projectDto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project not found: " + id));
        AppUser owner = userRepository.findById(projectDto.ownerId())
                .orElseThrow(() -> new NotFoundException("Owner not found: " + projectDto.ownerId()));

        project.setName(projectDto.name());
        project.setDomain(projectDto.domain());
        project.setOwner(owner);

        return ProjectMapper.toDto(projectRepository.save(project));
    }

    @Override
    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new NotFoundException("Project not found: " + id);
        }
        projectRepository.deleteById(id);
    }
}
