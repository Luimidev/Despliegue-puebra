package com.Integrador.BACKEND_SPRING.dto;

import lombok.Data;
import java.util.List;

@Data
public class CompraRequestDTO {
    private Integer idUsuario;
    private String medioPago;
    private List<ProductoCompraDTO> detalles;
}
