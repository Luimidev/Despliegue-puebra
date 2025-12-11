package com.Integrador.BACKEND_SPRING.model;


import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.OneToMany;
import java.util.List;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "producto")
public class Producto {

    public enum CategoriaProducto {
        Menu, 
        Plato_a_la_Carta, 
        Bebida
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CategoriaProducto categoria;

    @Column(length = 500)
    private String imgURL;

    private String entrada;
    private String platoFondo;
    private String nombre;

    @NotNull
    private Double precio;

    private int cantidad;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // Relación con detalles de pedido (opcional)
    @OneToMany(mappedBy = "producto")
    private List<DetallePedido> detallePedidos;
}