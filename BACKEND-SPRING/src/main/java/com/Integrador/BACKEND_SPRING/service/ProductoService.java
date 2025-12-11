package com.Integrador.BACKEND_SPRING.service;

import com.Integrador.BACKEND_SPRING.model.Producto;
import com.Integrador.BACKEND_SPRING.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> obtenerTodos() {
        return repository.findAll();
    }

    public Producto guardar(Producto producto) {
        // Validaciones según categoría
        switch (producto.getCategoria()) {
            case Menu -> {
                if (producto.getEntrada() == null || producto.getPlatoFondo() == null) {
                    throw new IllegalArgumentException("El menú debe tener entrada y plato de fondo");
                }
            }
            case Plato_a_la_Carta -> {
                if (producto.getPlatoFondo() == null) {
                    throw new IllegalArgumentException("El plato a la carta debe tener plato de fondo");
                }
            }
            case Bebida -> {
                if (producto.getNombre() == null) {
                    throw new IllegalArgumentException("La bebida debe tener un nombre");
                }
            }
            default -> throw new IllegalArgumentException("Categoría no válida");
        }

        return repository.save(producto);
    }

    public Producto actualizarProducto(Long id, Producto producto) {
        return repository.findById(id)
            .map(prod -> {
                prod.setCategoria(producto.getCategoria());
                prod.setNombre(producto.getNombre());
                prod.setPrecio(producto.getPrecio());
                prod.setCantidad(producto.getCantidad());
                prod.setDescripcion(producto.getDescripcion());
                prod.setEntrada(producto.getEntrada());
                prod.setPlatoFondo(producto.getPlatoFondo());
                return repository.save(prod);
            })
            .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
    }

    public boolean eliminarProducto(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
