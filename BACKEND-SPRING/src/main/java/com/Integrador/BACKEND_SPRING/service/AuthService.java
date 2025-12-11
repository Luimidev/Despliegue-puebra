package com.Integrador.BACKEND_SPRING.service;

import com.Integrador.BACKEND_SPRING.dto.*;
import com.Integrador.BACKEND_SPRING.model.Role;
import com.Integrador.BACKEND_SPRING.model.User;
import com.Integrador.BACKEND_SPRING.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Integrador.BACKEND_SPRING.security.JwtService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {
        if (!request.getEmail().endsWith("@utp.edu.pe")) {
            throw new IllegalArgumentException("El correo debe ser institucional (@utp.edu.pe)");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Las contraseñas no coinciden");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Role userRole = request.getRole() != null ? request.getRole() : Role.CLIENTE;

        User user = User.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(userRole)
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token, user.getRole(), user.getEmail(), user.getId());

    }
}

