package com.Integrador.BACKEND_SPRING.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Integrador.BACKEND_SPRING.model.User;
import com.Integrador.BACKEND_SPRING.repository.UserRepository;


@Service
public class UsuarioService {

    @Autowired
    private UserRepository usuarioRepository;

    public User obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }
}
