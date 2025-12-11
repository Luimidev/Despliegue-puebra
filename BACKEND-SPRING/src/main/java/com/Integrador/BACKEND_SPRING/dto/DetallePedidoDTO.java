package com.Integrador.BACKEND_SPRING.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetallePedidoDTO {
    private Long idProducto;
    private String nombreProducto;
    private int cantidad;
    private double subtotal;
}