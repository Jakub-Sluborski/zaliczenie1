package com.example.zaliczenie.service;

import com.example.zaliczenie.model.User;
import com.example.zaliczenie.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldHashPasswordAndSaveUser() {
        // GIVEN
        String rawPassword = "tajneHaslo123";
        String encodedPassword = "hash_!@#$";

        when(passwordEncoder.encode(rawPassword)).thenReturn(encodedPassword);

        // WHEN
        userService.registerUser("nowyUser", "test@example.com", rawPassword);

        // THEN
        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode(rawPassword);
    }
}