package com.example.zaliczenie.model;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null) {
            return false;
        }
        // min 8 znaków co najmniej jedna duża litera co najmniej jedna cyfra
        return password.matches("^(?=.*[0-9])(?=.*[A-Z]).{8,}$");
    }
}