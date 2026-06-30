package cl.duoc.tienda.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponse(
        Long id,
        String estado,
        BigDecimal total,
        LocalDateTime fecha
) {
}
