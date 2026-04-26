package com.caronatracker.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "service", "auth-service");
    }

    @PostMapping("/api/auth/login")
    public Map<String, String> login(@RequestBody(required = false) Object body) {
        return Map.of(
                "token", "placeholder-jwt-token",
                "message", "Auth service placeholder - to be implemented by Felipe"
        );
    }

    @PostMapping("/api/auth/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@RequestBody(required = false) Object body) {
        return Map.of("message", "User registration placeholder - to be implemented by Felipe");
    }
}
