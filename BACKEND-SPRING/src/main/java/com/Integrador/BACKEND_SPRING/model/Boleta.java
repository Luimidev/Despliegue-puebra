package com.Integrador.BACKEND_SPRING.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import java.time.LocalDate;



@Entity
@Data
@Table(name = "boleta")
public class Boleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroBoleta;

    private double total;

    private LocalDate fecha;

    private String medioPago;

    @Column(columnDefinition = "TEXT")
    private String qrData;

    // Relación con pedido
    @OneToOne
    @JoinColumn(name = "id_pedido")
    private Pedido idPedido;
}