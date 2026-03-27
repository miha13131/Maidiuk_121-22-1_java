package com.example.application.service.impl;

import com.example.application.dto.ExternalTodoDto;
import com.example.application.dto.TaskDto;
import com.example.application.entity.Project;
import com.example.application.entity.Task;
import com.example.application.entity.TaskStatus;
import com.example.application.exception.NotFoundException;
import com.example.application.mapper.TaskMapper;
import com.example.application.repository.ProjectRepository;
import com.example.application.repository.TaskRepository;
import com.example.application.service.ExternalImportService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ExternalImportServiceImpl implements ExternalImportService {

    private final RestTemplate restTemplate;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    @Value("${external.todo-api-url:https://jsonplaceholder.typicode.com/todos}")
    private String todoApiUrl;

    public ExternalImportServiceImpl(RestTemplate restTemplate,
                                     ProjectRepository projectRepository,
                                     TaskRepository taskRepository) {
        this.restTemplate = restTemplate;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskDto> importTodosToProject(Long projectId, int limit) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found: " + projectId));

        List<ExternalTodoDto> todos = restTemplate.exchange(
                todoApiUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ExternalTodoDto>>() {
                }
        ).getBody();

        if (todos == null || todos.isEmpty()) {
            return List.of();
        }

        List<TaskDto> result = new ArrayList<>();
        todos.stream().limit(Math.max(1, limit)).forEach(todo -> {
            Task task = new Task();
            task.setProject(project);
            task.setTitle(todo.title());
            task.setDetails("Imported from external API for source user " + todo.userId());
            task.setStatus(todo.completed() ? TaskStatus.DONE : TaskStatus.TODO);
            task.setExternalReferenceId(todo.id());
            result.add(TaskMapper.toDto(taskRepository.save(task)));
        });

        return result;
    }
}
