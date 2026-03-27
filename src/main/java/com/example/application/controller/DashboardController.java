package com.example.application.controller;

import com.example.application.service.ProjectService;
import com.example.application.service.TaskService;
import com.example.application.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final UserService userService;
    private final ProjectService projectService;
    private final TaskService taskService;

    public DashboardController(UserService userService, ProjectService projectService, TaskService taskService) {
        this.userService = userService;
        this.projectService = projectService;
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("users", userService.getAll());
        model.addAttribute("projects", projectService.getAll());
        model.addAttribute("tasks", taskService.getAll());
        return "dashboard";
    }
}
