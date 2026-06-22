package com.example.taxapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Size(max = 120, message = "Email cannot exceed 120 characters")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^(\\+234|0)[789][01]\\d{8}$",
            message = "Invalid Nigerian phone number (e.g. 08012345678 or +2348012345678)")
    private String phone;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
    private String password;

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "INDIVIDUAL|BUSINESS|FREELANCER|ACCOUNTANT",
            message = "Role must be one of: INDIVIDUAL, BUSINESS, FREELANCER, ACCOUNTANT",
            flags = Pattern.Flag.CASE_INSENSITIVE)  // ← makes it case-insensitive
    private String role;
}