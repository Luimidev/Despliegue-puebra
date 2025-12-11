package com.Integrador.BACKEND_SPRING.model;

public enum Role {
    ADMIN,
    MOZO,
    CLIENTE;

    public static Role fromString(String role) {
        try {
            return Role.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            return CLIENTE; // valor por defecto
        }
    }
}