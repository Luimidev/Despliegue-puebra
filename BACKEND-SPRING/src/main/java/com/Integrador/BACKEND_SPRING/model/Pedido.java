package com.Integrador.BACKEND_SPRING.model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.EnumType;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    private Double total;

    @Enumerated(EnumType.STRING)
    private EstadoPedido estado= EstadoPedido.PAGADO;;

    // Relación con usuario
    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private User idUsuario;

    // Relación con boleta (1 pedido → 1 boleta)
    @OneToOne(mappedBy = "idPedido", cascade = CascadeType.ALL)
    private Boleta boleta;

    // Relación con detalles de pedido
    @OneToMany(mappedBy = "idPedido", cascade = CascadeType.ALL)
    private List<DetallePedido> detalles;
}

