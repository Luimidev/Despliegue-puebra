package com.Integrador.BACKEND_SPRING.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Integrador.BACKEND_SPRING.model.Producto;
import java.util.List;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoria(Producto.CategoriaProducto categoria);
}