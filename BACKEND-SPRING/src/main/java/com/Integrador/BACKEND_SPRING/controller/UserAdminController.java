package com.Integrador.BACKEND_SPRING.controller;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
 import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Integrador.BACKEND_SPRING.dto.UserAdminDTO;
import com.Integrador.BACKEND_SPRING.model.User;
import com.Integrador.BACKEND_SPRING.model.Role;
import com.Integrador.BACKEND_SPRING.repository.UserRepository;
import com.Integrador.BACKEND_SPRING.dto.UpdateRoleRequest;


@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserAdminController {

    private final UserRepository userRepository;

    public UserAdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Listar todos los usuarios (DTO seguro)
    @GetMapping
    public List<UserAdminDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserAdminDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getRole()))
                .collect(Collectors.toList());
    }

    // Obtener un usuario por ID (DTO seguro)
    @GetMapping("/{id}")
    public ResponseEntity<UserAdminDTO> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(u -> new UserAdminDTO(u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getRole()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Cambiar rol de un usuario
    @PutMapping("/{id}/role")
    public ResponseEntity<UserAdminDTO> updateUserRole(@PathVariable Long id, @RequestBody UpdateRoleRequest request) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setRole(request.getRole());
                    userRepository.save(user);
                    return new UserAdminDTO(user.getId(), user.getNombre(), user.getApellido(), user.getEmail(), user.getRole());
                })
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
