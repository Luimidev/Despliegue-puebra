package com.Integrador.BACKEND_SPRING.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Integrador.BACKEND_SPRING.model.Producto;
import com.Integrador.BACKEND_SPRING.service.ProductoService;
import com.Integrador.BACKEND_SPRING.dto.ProductoDTO;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200") 


public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

   @GetMapping
public List<ProductoDTO> obtenerTodos() {
    return service.obtenerTodos().stream()
                  .map(p -> new ProductoDTO(
                          p.getId(),
                          p.getCategoria().name(),
                          p.getNombre(),
                          p.getEntrada(),
                          p.getPlatoFondo(),
                          p.getPrecio(),
                          p.getCantidad(),
                          p.getDescripcion(),
                          p.getImgURL()
                  ))
                  .collect(Collectors.toList());
}


    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return service.guardar(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        Producto actualizado = service.actualizarProducto(id, producto);
        if (actualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        if (service.eliminarProducto(id)) return ResponseEntity.ok().build();
        return ResponseEntity.notFound().build();
    }
}
