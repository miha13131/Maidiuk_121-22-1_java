package com.example.application.controller;

import com.example.application.dto.TaskDto;
import com.example.application.service.ExternalImportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final ExternalImportService externalImportService;

    public ImportController(ExternalImportService externalImportService) {
        this.externalImportService = externalImportService;
    }

    @PostMapping("/project/{projectId}/todos")
    public List<TaskDto> importTodos(@PathVariable Long projectId,
                                     @RequestParam(defaultValue = "5") int limit) {
        return externalImportService.importTodosToProject(projectId, limit);
    }
}
