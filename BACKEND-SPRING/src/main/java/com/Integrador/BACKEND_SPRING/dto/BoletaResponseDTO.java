package com.Integrador.BACKEND_SPRING.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoletaResponseDTO {
    private String numeroBoleta;
    private LocalDate fecha;
    private String medioPago;
    private String nombreUsuario;
    private String apellidoUsuario;
    private double total;
    private String qrData;

    private List<DetallePedidoDTO> detalles;
}

