package com.Integrador.BACKEND_SPRING.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Integrador.BACKEND_SPRING.dto.BoletaResponseDTO;
import com.Integrador.BACKEND_SPRING.dto.DetallePedidoDTO;
import com.Integrador.BACKEND_SPRING.dto.PedidoCompletoDTO;
import com.Integrador.BACKEND_SPRING.model.Boleta;
import com.Integrador.BACKEND_SPRING.model.DetallePedido;
import com.Integrador.BACKEND_SPRING.model.EstadoPedido;
import com.Integrador.BACKEND_SPRING.model.Pedido;
import com.Integrador.BACKEND_SPRING.model.Producto;
import com.Integrador.BACKEND_SPRING.repository.BoletaRepository;
import com.Integrador.BACKEND_SPRING.repository.DetallePedidoRepository;
import com.Integrador.BACKEND_SPRING.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepo;

    @Autowired
    private DetallePedidoRepository detalleRepo;

    @Autowired
    private BoletaRepository boletaRepo;

    public List<PedidoCompletoDTO> getPedidosPorUsuario(Long idUsuario, String rol) {
    List<Pedido> pedidos = pedidoRepo.findByIdUsuario_Id(idUsuario);
    List<PedidoCompletoDTO> resultado = new ArrayList<>();

    for (Pedido pedido : pedidos) {
        // Filtrar según rol
        if (rol.equalsIgnoreCase("CLIENTE") && pedido.getEstado() == EstadoPedido.EN_PREPARACION) {
            continue;
        }

        PedidoCompletoDTO dto = new PedidoCompletoDTO();
        dto.setIdPedido(pedido.getId());
        dto.setFecha(pedido.getFecha());
        dto.setTotal(pedido.getTotal());
        dto.setEstado(pedido.getEstado().name());

        // Detalles del pedido
        List<DetallePedido> detalles = detalleRepo.findByIdPedido(pedido);
        List<DetallePedidoDTO> detallesDTO = new ArrayList<>();
        for (DetallePedido det : detalles) {
            Producto prod = det.getProducto();
            DetallePedidoDTO detDTO = new DetallePedidoDTO();
            detDTO.setIdProducto(prod.getId());
            detDTO.setNombreProducto(det.getProducto().getPlatoFondo()); 
            detDTO.setCantidad(det.getCantidad());
            detDTO.setSubtotal(det.getSubtotal());
            detallesDTO.add(detDTO);
        }
        dto.setDetalles(detallesDTO);

        // Boleta con detalles completos
        Boleta boleta = boletaRepo.findByIdPedido(pedido);
        if (boleta != null) {
            BoletaResponseDTO boletaDTO = new BoletaResponseDTO();
            boletaDTO.setNumeroBoleta(boleta.getNumeroBoleta());
            boletaDTO.setFecha(boleta.getFecha());
            boletaDTO.setTotal(boleta.getTotal());
            boletaDTO.setMedioPago(boleta.getMedioPago());
            boletaDTO.setNombreUsuario(pedido.getIdUsuario().getNombre());
            boletaDTO.setApellidoUsuario(pedido.getIdUsuario().getApellido());
            boletaDTO.setDetalles(detallesDTO);
            boletaDTO.setQrData(boleta.getQrData());
            dto.setBoleta(boletaDTO);
        }

        resultado.add(dto);
    }

    return resultado;
}

            //METODO AGREGADOS PARA LOGICA DE ROLES -----MODIFICACION-----

            // Método para obtener todos los pedidos ordenados del último al primero
public List<PedidoCompletoDTO> getTodosLosPedidosOrdenados(String rol) {
    // Obtener todos los pedidos
    List<Pedido> pedidos = pedidoRepo.findAll();

    // Ordenar por fecha descendente (del más reciente al más antiguo)
    pedidos.sort((p1, p2) -> p2.getFecha().compareTo(p1.getFecha()));

    List<PedidoCompletoDTO> resultado = new ArrayList<>();

    for (Pedido pedido : pedidos) {
        // Aquí puedes filtrar por rol si quieres
        resultado.add(convertirAPedidoCompletoDTO(pedido));
    }

    return resultado;
}

 //  Obtener pedido por ID
    public PedidoCompletoDTO getPedidoById(Long idPedido) {

        Pedido pedido = pedidoRepo.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        return convertirAPedidoCompletoDTO(pedido);
    }

    //Actualizar estado del pedido según rol
    public PedidoCompletoDTO actualizarEstado(Long idPedido, EstadoPedido nuevoEstado) {

    Pedido pedido = pedidoRepo.findById(idPedido)
            .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

    EstadoPedido estadoActual = pedido.getEstado();

    // Validar transiciones permitidas
    boolean transicionValida =
            (estadoActual == EstadoPedido.PAGADO && nuevoEstado == EstadoPedido.EN_PREPARACION) ||
            (estadoActual == EstadoPedido.EN_PREPARACION && nuevoEstado == EstadoPedido.POR_RECOGER) ||
            (estadoActual == EstadoPedido.POR_RECOGER && nuevoEstado == EstadoPedido.ENTREGADO);

    if (!transicionValida) {
        throw new RuntimeException(
                "Transición no válida: " + estadoActual + " → " + nuevoEstado
        );
    }

    // Aplicar cambio
    pedido.setEstado(nuevoEstado);
    pedidoRepo.save(pedido);

    return convertirAPedidoCompletoDTO(pedido);
}


    //Método privado para convertir Pedido a PedidoCompletoDTO
    private PedidoCompletoDTO convertirAPedidoCompletoDTO(Pedido pedido) {

        PedidoCompletoDTO dto = new PedidoCompletoDTO();
        dto.setIdPedido(pedido.getId());
        dto.setFecha(pedido.getFecha());
        dto.setTotal(pedido.getTotal());
        dto.setEstado(pedido.getEstado().name());

        // Detalles del pedido
        List<DetallePedido> detalles = detalleRepo.findByIdPedido(pedido);
        List<DetallePedidoDTO> detallesDTO = new ArrayList<>();

        for (DetallePedido det : detalles) {
            Producto prod = det.getProducto();
            DetallePedidoDTO detDTO = new DetallePedidoDTO();
            detDTO.setIdProducto(prod.getId());
            detDTO.setNombreProducto(prod.getPlatoFondo());
            detDTO.setCantidad(det.getCantidad());
            detDTO.setSubtotal(det.getSubtotal());
            detallesDTO.add(detDTO);
        }

        dto.setDetalles(detallesDTO);

        // Boleta
        Boleta boleta = boletaRepo.findByIdPedido(pedido);
        if (boleta != null) {
            BoletaResponseDTO boletaDTO = new BoletaResponseDTO();
            boletaDTO.setNumeroBoleta(boleta.getNumeroBoleta());
            boletaDTO.setFecha(boleta.getFecha());
            boletaDTO.setTotal(boleta.getTotal());
            boletaDTO.setMedioPago(boleta.getMedioPago());
            boletaDTO.setNombreUsuario(pedido.getIdUsuario().getNombre());
            boletaDTO.setDetalles(detallesDTO);
            boletaDTO.setQrData(boleta.getQrData());
            dto.setBoleta(boletaDTO);
        }

        return dto;
    }
}