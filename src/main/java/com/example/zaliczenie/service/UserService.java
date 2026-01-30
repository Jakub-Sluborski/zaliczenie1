package com.example.zaliczenie.service;

import com.example.zaliczenie.model.User;
import com.example.zaliczenie.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Wstrzykiwanie zależności przez konstruktor
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Metoda do rejestracji
    public void registerUser(String username, String email, String password) {
        // Sprawdzamy czy login jest zajęty
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Ta nazwa użytkownika jest już zajęta. Wybierz inną.");
        }

        // Sprawdzamy czy email jest zajęty
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Ten adres email jest już zarejestrowany.");
        }

        // Jeśli ok tworzymy użytkownika
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        // Haszowanie hasła
        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);
    }
}