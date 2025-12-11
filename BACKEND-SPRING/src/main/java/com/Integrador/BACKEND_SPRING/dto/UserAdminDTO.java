package com.Integrador.BACKEND_SPRING.dto;
import com.Integrador.BACKEND_SPRING.model.Role;
import lombok.Data;

@Data
public class UserAdminDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private Role role;

    // Constructor
    public UserAdminDTO(Long id, String nombre, String apellido, String email, Role role) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.role = role;
    }
}
