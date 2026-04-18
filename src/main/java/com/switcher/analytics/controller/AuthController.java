package com.switcher.analytics.controller;

import com.switcher.analytics.dto.AuthResponse;
import com.switcher.analytics.dto.LoginRequest;
import com.switcher.analytics.dto.RegisterRequest;
import com.switcher.analytics.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/test")
    public String test(org.springframework.security.core.Authentication authentication) {
        return "Authenticated userId: " + authentication.getPrincipal();
    }
}