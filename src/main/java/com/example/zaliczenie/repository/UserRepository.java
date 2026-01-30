package com.example.zaliczenie.repository;

import com.example.zaliczenie.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    // Spring Data automatycznie wygeneruje zapytanie SQL na podstawie nazwy metody
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}