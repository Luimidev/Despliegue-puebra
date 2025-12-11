package com.Integrador.BACKEND_SPRING.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.Integrador.BACKEND_SPRING.model.DetallePedido;
import com.Integrador.BACKEND_SPRING.model.Pedido;

import java.util.List;


@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
    @Query("SELECT d FROM DetallePedido d JOIN FETCH d.producto WHERE d.idPedido = :pedido")
List<DetallePedido> findByIdPedido(@Param("pedido") Pedido pedido);

}

