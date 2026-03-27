package com.example.application.service.impl;

import com.example.application.dto.TaskDto;
import com.example.application.entity.Project;
import com.example.application.entity.Task;
import com.example.application.exception.NotFoundException;
import com.example.application.mapper.TaskMapper;
import com.example.application.repository.ProjectRepository;
import com.example.application.repository.TaskRepository;
import com.example.application.service.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskServiceImpl(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public TaskDto create(TaskDto taskDto) {
        Project project = projectRepository.findById(taskDto.projectId())
                .orElseThrow(() -> new NotFoundException("Project not found: " + taskDto.projectId()));
        Task task = new Task();
        task.setTitle(taskDto.title());
        task.setDetails(taskDto.details());
        task.setStatus(taskDto.status());
        task.setExternalReferenceId(taskDto.externalReferenceId());
        task.setProject(project);
        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAll() {
        return taskRepository.findAll().stream().map(TaskMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId).stream().map(TaskMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getById(Long id) {
        return taskRepository.findById(id).map(TaskMapper::toDto)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
    }

    @Override
    public TaskDto update(Long id, TaskDto taskDto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found: " + id));
        Project project = projectRepository.findById(taskDto.projectId())
                .orElseThrow(() -> new NotFoundException("Project not found: " + taskDto.projectId()));

        task.setTitle(taskDto.title());
        task.setDetails(taskDto.details());
        task.setStatus(taskDto.status());
        task.setExternalReferenceId(taskDto.externalReferenceId());
        task.setProject(project);

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new NotFoundException("Task not found: " + id);
        }
        taskRepository.deleteById(id);
    }
}
