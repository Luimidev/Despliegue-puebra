package com.Integrador.BACKEND_SPRING.service;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Integrador.BACKEND_SPRING.dto.ProductoCompraDTO;
import com.Integrador.BACKEND_SPRING.model.DetallePedido;
import com.Integrador.BACKEND_SPRING.model.EstadoPedido;
import com.Integrador.BACKEND_SPRING.model.Pedido;
import com.Integrador.BACKEND_SPRING.model.Producto;
import com.Integrador.BACKEND_SPRING.repository.DetallePedidoRepository;
import com.Integrador.BACKEND_SPRING.repository.PedidoRepository;
import com.Integrador.BACKEND_SPRING.repository.ProductoRepository;
import com.Integrador.BACKEND_SPRING.model.Boleta;
import com.Integrador.BACKEND_SPRING.repository.BoletaRepository;
import com.Integrador.BACKEND_SPRING.model.User;
import com.Integrador.BACKEND_SPRING.repository.UserRepository;




@Service
public class CompraService {

    @Autowired
    ProductoRepository productoRepo;

    @Autowired
    PedidoRepository pedidoRepo;

    @Autowired
    DetallePedidoRepository detalleRepo;

    @Autowired
    BoletaRepository boletaRepo;

    @Autowired
    UserRepository userRepo;


    public Boleta comprar(Long idUsuario, List<ProductoCompraDTO> detalles, String medioPago) {

        double total = 0;

        // 1. Validar stock
        for (ProductoCompraDTO d : detalles) {
            Producto p = productoRepo.findById(d.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (p.getCantidad() < d.getCantidad()) {
                throw new RuntimeException("No hay suficiente stock de: " + p.getNombre());
            }
        }

        // 2. Descontar stock
        for (ProductoCompraDTO d : detalles) {
            Producto p = productoRepo.findById(d.getIdProducto()).orElseThrow();
            p.setCantidad(p.getCantidad() - d.getCantidad());
            productoRepo.save(p);
        }

        //3. Obtener el usuario (CAMBIO NECESARIO)
        User usuario = userRepo.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 4. Crear pedido
        Pedido pedido = new Pedido();
        pedido.setIdUsuario(usuario);  // antes era Long
        pedido.setFecha(LocalDate.now());
        pedido.setEstado(EstadoPedido.PAGADO);
        pedido.setTotal(0.0);
        pedido = pedidoRepo.save(pedido);

        // 5. Crear detalles
        for (ProductoCompraDTO d : detalles) {
            Producto p = productoRepo.findById(d.getIdProducto()).orElseThrow();

            DetallePedido det = new DetallePedido();
            det.setIdPedido(pedido);  // antes era pedido.getId()
            det.setProducto(p);     // antes era p.getId()
            det.setCantidad(d.getCantidad());
            det.setSubtotal(p.getPrecio() * d.getCantidad());

            total += det.getSubtotal();

            detalleRepo.save(det);
        }

        // 6. Actualizar total
        pedido.setTotal(total);
        pedidoRepo.save(pedido);

        // 7. Generar boleta con el pedido
        Boleta boleta = generarBoleta(pedido, total, medioPago);

        return boleta;
    }


    // NUEVA FIRMA: ahora recibe un Pedido
    public Boleta generarBoleta(Pedido pedido, double total, String medioPago) {

        String numeroBoleta = "BOL-" + System.currentTimeMillis();
        LocalDate fecha = LocalDate.now();

        String qrData =
                "BOLETA=" + numeroBoleta +
                ";USUARIO=" + pedido.getIdUsuario().getId() +
                ";TOTAL=" + total +
                ";PAGO=" + medioPago +
                ";FECHA=" + fecha;

        Boleta boleta = new Boleta();
        boleta.setNumeroBoleta(numeroBoleta);
        boleta.setIdPedido(pedido);    // antes era Long
        boleta.setTotal(total);
        boleta.setFecha(fecha);
        boleta.setMedioPago(medioPago);
        boleta.setQrData(qrData);

        boletaRepo.save(boleta);

        return boleta;
    }
}
