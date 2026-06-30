package cl.duoc.tienda.service;

import cl.duoc.tienda.dto.ItemPedidoRequest;
import cl.duoc.tienda.dto.PedidoRequest;
import cl.duoc.tienda.dto.PedidoResponse;
import cl.duoc.tienda.model.DetallePedido;
import cl.duoc.tienda.model.Pedido;
import cl.duoc.tienda.model.Producto;
import cl.duoc.tienda.repository.PedidoRepository;
import cl.duoc.tienda.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public PedidoResponse crearPedido(PedidoRequest request) {
        Pedido pedido = new Pedido();
        pedido.setNombreCliente(request.nombreCliente());
        pedido.setCorreoCliente(request.correoCliente());
        pedido.setTelefono(request.telefono());
        pedido.setDireccion(request.direccion());
        pedido.setMetodoPago(request.metodoPago());
        pedido.setEstado("REGISTRADO");
        pedido.setFecha(LocalDateTime.now());

        List<DetallePedido> detalles = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedidoRequest item : request.items()) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + item.productoId()));

            if (producto.getStock() < item.cantidad()) {
                throw new IllegalArgumentException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad()));
            total = total.add(subtotal);

            DetallePedido detalle = new DetallePedido(
                    producto.getId(),
                    producto.getNombre(),
                    item.cantidad(),
                    producto.getPrecio(),
                    subtotal
            );
            detalles.add(detalle);

            producto.setStock(producto.getStock() - item.cantidad());
            productoRepository.save(producto);
        }

        pedido.setDetalles(detalles);
        pedido.setTotal(total);

        Pedido guardado = pedidoRepository.save(pedido);
        return new PedidoResponse(guardado.getId(), guardado.getEstado(), guardado.getTotal(), guardado.getFecha());
    }
}
