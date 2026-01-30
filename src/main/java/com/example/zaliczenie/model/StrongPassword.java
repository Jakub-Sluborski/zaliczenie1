package com.example.zaliczenie.model; // lub com.example.zaliczenie.validation

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StrongPasswordValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface StrongPassword {
    String message() default "Hasło musi mieć min. 8 znaków, 1 dużą literę i 1 cyfrę";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}