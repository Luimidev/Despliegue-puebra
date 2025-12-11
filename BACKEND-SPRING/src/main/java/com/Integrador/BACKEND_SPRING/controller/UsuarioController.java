package com.Integrador.BACKEND_SPRING.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Integrador.BACKEND_SPRING.dto.UsuarioDTO;
import com.Integrador.BACKEND_SPRING.model.User;
import com.Integrador.BACKEND_SPRING.service.UsuarioService;



@RestController
@RequestMapping("/api/perfil")
@CrossOrigin(origins = "http://localhost:4200") 
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // ENDPOINT: obtener perfil del usuario por ID
    @GetMapping("/{id}")
public ResponseEntity<UsuarioDTO> obtenerPerfil(@PathVariable Long id) {

    User usuario = usuarioService.obtenerUsuarioPorId(id);

    if (usuario == null) {
        return ResponseEntity.notFound().build();
    }

    UsuarioDTO dto = new UsuarioDTO(
        usuario.getId(),
        usuario.getNombre(),
        usuario.getApellido(),
        usuario.getEmail()
    );

    return ResponseEntity.ok(dto);
}

}
