package com.Integrador.BACKEND_SPRING.repository;

import com.Integrador.BACKEND_SPRING.model.Boleta;
import com.Integrador.BACKEND_SPRING.model.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {
    Boleta findByIdPedido(Pedido pedido);
}