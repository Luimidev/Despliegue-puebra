package com.Integrador.BACKEND_SPRING.util;

import com.Integrador.BACKEND_SPRING.model.EstadoPedido;
import com.Integrador.BACKEND_SPRING.model.Pedido;

public class EstadoPedidoUtils {

    public static boolean puedeTransitar(EstadoPedido actual, EstadoPedido siguiente) {
        switch (actual) {
            case PAGADO:
                return siguiente == EstadoPedido.EN_PREPARACION || siguiente == EstadoPedido.ANULADO;
            case EN_PREPARACION:
                return siguiente == EstadoPedido.POR_RECOGER || siguiente == EstadoPedido.ANULADO;
            case POR_RECOGER:
                return siguiente == EstadoPedido.ENTREGADO;
            case ENTREGADO:
            case ANULADO:
                return false; // ya no se puede cambiar
            default:
                return false;
        }
    }

    public static void cambiarEstado(Pedido pedido, EstadoPedido siguiente) {
        if (puedeTransitar(pedido.getEstado(), siguiente)) {
            pedido.setEstado(siguiente);
        } else {
            throw new IllegalStateException(
                "Transición no permitida: " + pedido.getEstado() + " -> " + siguiente);
        }
    }
}