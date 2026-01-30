package com.example.zaliczenie.service;

import com.example.zaliczenie.model.Task;
import com.example.zaliczenie.model.User;
import com.example.zaliczenie.repository.TaskRepository;
import com.example.zaliczenie.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // pobierz zadania tylko dla zalogowanego użytkownika
    public List<Task> findUserTasks(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono użytkownika"));
        return taskRepository.findAllByUser(user);
    }

    // dodaj zadanie i przypisz je do użytkownika
    public void createTask(String description, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono użytkownika"));

        Task task = new Task();
        task.setDescription(description);
        task.setUser(user); // wiążemy zadanie z użytkownikiem
        taskRepository.save(task);
    }
}