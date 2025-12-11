package com.Integrador.BACKEND_SPRING.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoCompletoDTO {
    private Long idPedido;
    private LocalDate fecha;
    private double total;
    private List<DetallePedidoDTO> detalles;
    private BoletaResponseDTO boleta;
    private String estado;
}
