package com.Integrador.BACKEND_SPRING.model;

public enum EstadoPedido {
    PAGADO,          // Pedido pagado por el cliente
    EN_PREPARACION,  // Pedido en cocina / mozo está preparando
    POR_RECOGER,     // Pedido listo para que el cliente recoja
    ENTREGADO,       // Pedido entregado al cliente
    ANULADO          // Pedido cancelado
}
