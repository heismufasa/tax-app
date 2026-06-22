package com.example.taxapp.controller;

import com.example.taxapp.dto.AuthResponse;
import com.example.taxapp.dto.LoginRequest;
import com.example.taxapp.dto.SignupRequest;
import com.example.taxapp.entity.User;
import com.example.taxapp.repository.UserRepository;
import com.example.taxapp.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest request) {

        // Trim and normalize role (case-insensitive)
        String role = request.getRole().trim().toUpperCase();

        // Allow all four roles
        if (!Set.of("INDIVIDUAL", "BUSINESS", "FREELANCER", "ACCOUNTANT").contains(role)) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, "Invalid role. Allowed: INDIVIDUAL, BUSINESS, FREELANCER, ACCOUNTANT", null));
        }

        // Trim other fields too
        String email = request.getEmail().trim();
        String phone = request.getPhone().trim();

        if (userRepository.existsByEmail(email)) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, "Email already exists", null));
        }

        if (userRepository.existsByPhone(phone)) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, "Phone already exists", null));
        }

        User user = new User();
        user.setFullName(request.getFullName().trim());
        user.setEmail(email);
        user.setPhone(phone);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);  // stored as uppercase

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        return ResponseEntity.ok(new AuthResponse(token, "Signup successful", role));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

        String email = request.getEmail().trim();

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse(null, "Invalid email or password", null));
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        return ResponseEntity.ok(new AuthResponse(token, "Login successful", user.getRole()));
    }
}