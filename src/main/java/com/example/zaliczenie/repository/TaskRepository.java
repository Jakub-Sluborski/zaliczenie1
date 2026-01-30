package com.example.zaliczenie.repository;

import com.example.zaliczenie.model.Task;
import com.example.zaliczenie.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    // znajdź wszystkie zadania gdzie pole "user" równa się podanemu
    List<Task> findAllByUser(User user);
}