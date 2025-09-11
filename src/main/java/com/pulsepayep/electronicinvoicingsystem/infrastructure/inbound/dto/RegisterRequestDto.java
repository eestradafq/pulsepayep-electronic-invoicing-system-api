package com.pulsepayep.electronicinvoicingsystem.infrastructure.inbound.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequestDto(
    @NotBlank(message = "firstName is required")
        @Size(min = 2, max = 100, message = "firstName must be between 2 and 100 characters")
        String firstName,
    @NotBlank(message = "lastName is required")
        @Size(min = 2, max = 100, message = "lastName must be between 2 and 100 characters")
        String lastName,
    @NotBlank(message = "Username is required")
        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        @Pattern(
            regexp = "^[a-zA-Z0-9_.-]+$",
            message = "Username can only contain letters, numbers, dots, underscores, and hyphens")
        String username,
    @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        @Size(max = 150, message = "Email must not exceed 150 characters")
        String email,
    @Size(max = 20, message = "phoneNumber must not exceed 20 characters")
        @Pattern(regexp = "^[+]?[0-9\\-\\s()]*$", message = "phoneNumber number format is invalid")
        String phoneNumber,
    String documentType,
    String documentNumber,
    @NotBlank(message = "Password is required")
        @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
        @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$",
            message =
                "Password must contain at least one lowercase letter, one uppercase letter, one digit, and one special character")
        String password,
    @NotBlank(message = "Password confirmation is required") String confirmPassword) {}
