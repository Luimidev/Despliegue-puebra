package com.Integrador.BACKEND_SPRING.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Integrador.BACKEND_SPRING.model.Pedido;



@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByIdUsuario_Id(Long idUsuario);
    List<Pedido> findAllByOrderByFechaDesc();

}

