package com.example.zaliczenie.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Zasoby statyczne i strony publiczne
                        .requestMatchers("/register", "/login", "/css/**", "/error").permitAll()
                        // Wszystko inne wymaga logowania
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login") // Wskazujemy własny endpoint logowania
                        .permitAll()
                        .defaultSuccessUrl("/", true)
                )
                // Wylogowywanie
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout") // Przekierowanie po wylogowaniu
                        .invalidateHttpSession(true)       // Niszczy sesję po stronie serwera
                        .deleteCookies("JSESSIONID")       // Usuwa ciasteczko sesyjne
                        .permitAll()
                )
                .headers(headers -> headers
                        //  Blokuje osadzanie w <iframe> (Ochrona przed Clickjackingiem)
                        .frameOptions(frame -> frame.deny())

                        //  Content Security Policy (Ochrona przed XSS)
                        .contentSecurityPolicy(csp -> csp
                                .policyDirectives("default-src 'self'")
                        )

                        .referrerPolicy(referrer -> referrer
                                .policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN)
                        )
                );

        return http.build();
    }
}