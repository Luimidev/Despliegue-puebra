package com.Integrador.BACKEND_SPRING.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Integrador.BACKEND_SPRING.dto.PedidoCompletoDTO;
import com.Integrador.BACKEND_SPRING.model.EstadoPedido;
import com.Integrador.BACKEND_SPRING.service.PedidoService;
import java.util.Map;


@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping("/usuario/{idUsuario}")
    public List<PedidoCompletoDTO> getPedidosByUsuario(
            @PathVariable Long idUsuario,
            @RequestParam(required = false, defaultValue = "CLIENTE") String rol
    ) {
        // rol puede ser CLIENTE, MOZO, COCINA, ADMIN
        return pedidoService.getPedidosPorUsuario(idUsuario, rol);
    }

    // Obtener un pedido por ID (para admin, mozo, cocina)
    @GetMapping("/{idPedido}")
    public PedidoCompletoDTO getPedidoById(@PathVariable Long idPedido) {
        return pedidoService.getPedidoById(idPedido);
    }

    // Cambiar estado del pedido 
    @PutMapping("/{idPedido}/estado")
public PedidoCompletoDTO actualizarEstado(
        @PathVariable Long idPedido,
        @RequestBody Map<String, String> body
) {
    EstadoPedido nuevoEstado = EstadoPedido.valueOf(body.get("estado"));
    return pedidoService.actualizarEstado(idPedido, nuevoEstado);
}


    // 4️⃣ Listar todos los pedidos ordenados (último primero)
    @GetMapping
    public List<PedidoCompletoDTO> getTodosLosPedidos(
            @RequestParam(required = false, defaultValue = "ADMIN") String rol
    ) {
        return pedidoService.getTodosLosPedidosOrdenados(rol);
    }
}
