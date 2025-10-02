package com.backend.personal_finance_app.controller;

import com.backend.personal_finance_app.dto.LoginRequest;
import com.backend.personal_finance_app.dto.SignupRequest;
import com.backend.personal_finance_app.dto.JwtResponse;
import com.backend.personal_finance_app.model.User;
import com.backend.personal_finance_app.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody SignupRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
