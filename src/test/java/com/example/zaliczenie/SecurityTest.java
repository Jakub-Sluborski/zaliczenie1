package com.example.zaliczenie;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRedirectUnauthenticatedUserToLogin() throws Exception {
        // Testujemy scenariusz: Niezalogowany użytkownik wchodzi na chronioną stronę "/tasks"
        mockMvc.perform(get("/tasks"))
                // Oczekujemy statusu 302 (Found/Redirect)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void shouldAllowAccessToPublicEndpoints() throws Exception {
        // Testujemy scenariusz: Użytkownik wchodzi na stronę logowania
        mockMvc.perform(get("/login"))
                // Oczekujemy statusu 200 OK (strona dostępna dla każdego)
                .andExpect(status().isOk());
    }
}