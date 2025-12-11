package com.Integrador.BACKEND_SPRING.dto;
import lombok.Data;

@Data
public class ProductoDTO {
    private Long id;
    private String categoria;
    private String nombre;
    private String entrada;
    private String platoFondo;
    private Double precio;
    private int cantidad;
    private String descripcion;
    private String imgURL;

    public ProductoDTO(Long id, String categoria, String nombre, String entrada,
                       String platoFondo, Double precio, int cantidad, String descripcion, String imgURL) {
        this.id = id;
        this.categoria = categoria;
        this.nombre = nombre;
        this.entrada = entrada;
        this.platoFondo = platoFondo;
        this.precio = precio;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.imgURL = imgURL;
    }

}