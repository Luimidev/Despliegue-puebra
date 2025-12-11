package com.Integrador.BACKEND_SPRING.dto;

import com.Integrador.BACKEND_SPRING.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Role role;
    private String email;
    private Long id;
}