package com.example.zaliczenie.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
public class SecurityEvents {

    private static final Logger logger = LoggerFactory.getLogger(SecurityEvents.class);

    // Reaguj na udane logowanie
    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();
        logger.info("UDANE LOGOWANIE użytkownika: {}", username);
    }

    // Reaguj na błędne hasło lub brak użytkownika
    @EventListener
    public void onFailure(AbstractAuthenticationFailureEvent event) {
        String username = event.getAuthentication().getName();
        String error = event.getException().getMessage();

        // Logujemy próbę włamania
        logger.warn("NIEUDANA PRÓBA LOGOWANIA dla: {} | Powód: {}", username, error);
    }
}