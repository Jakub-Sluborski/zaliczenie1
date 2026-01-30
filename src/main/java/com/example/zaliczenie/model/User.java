package com.example.zaliczenie.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @NotBlank(message = "Nazwa użytkownika jest wymagana")
    @Size(min = 3, message = "Nazwa użytkownika musi mieć co najmniej 3 znaki")
    private String username;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Email jest wymagany")
    @Email(message = "Niepoprawny format adresu email")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "Hasło jest wymagane")
    @StrongPassword
    private String password;
}