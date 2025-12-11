package com.Integrador.BACKEND_SPRING.controller;



import com.Integrador.BACKEND_SPRING.dto.*;
import com.Integrador.BACKEND_SPRING.service.*;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

@PostMapping("/register")
public ResponseEntity<Map<String, String>> register(@RequestBody RegisterRequest request) {
    Map<String, String> response = new HashMap<>();

    try {
        authService.register(request);
        response.put("message", "Usuario registrado correctamente");
        return ResponseEntity.ok(response);
    } catch (IllegalArgumentException e) {
        response.put("error", e.getMessage());
        return ResponseEntity.badRequest().body(response);
    }
}


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
