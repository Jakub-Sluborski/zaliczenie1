package com.example.zaliczenie.controller;

import com.example.zaliczenie.model.User;
import com.example.zaliczenie.service.UserService;
import jakarta.validation.Valid; // WAŻNE!
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user,
                               BindingResult bindingResult,
                               Model model) {

        // Błędy walidacji formularza np. puste pole
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            // Próba zapisu (tu Service sprawdzi duplikaty)
            userService.registerUser(user.getUsername(), user.getEmail(), user.getPassword());
            return "redirect:/login";

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";

        } catch (Exception e) {
            model.addAttribute("error", "Wystąpił błąd systemu. Spróbuj ponownie.");
            return "register";
        }
    }
}