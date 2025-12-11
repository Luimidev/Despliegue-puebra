package com.Integrador.BACKEND_SPRING.dto;
import lombok.Data;


@Data

public class UsuarioDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;

    // Constructor
    public UsuarioDTO(Long id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

}