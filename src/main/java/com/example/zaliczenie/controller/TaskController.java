package com.example.zaliczenie.controller;

import com.example.zaliczenie.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public String listTasks(Model model, Principal principal) {
        // Principal.getName() zwraca login aktualnie zalogowanego użytkownika
        String username = principal.getName();
        model.addAttribute("tasks", taskService.findUserTasks(username));
        return "tasks";
    }

    @PostMapping("/tasks")
    public String addTask(@RequestParam String description, Principal principal) {
        taskService.createTask(description, principal.getName());
        return "redirect:/tasks";
    }
}