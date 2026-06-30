package cl.duoc.tiendaapp.data.model

data class PedidoRequest(
    val nombreCliente: String,
    val correoCliente: String,
    val telefono: String,
    val direccion: String,
    val metodoPago: String,
    val items: List<ItemPedidoRequest>
)

data class ItemPedidoRequest(
    val productoId: Long,
    val cantidad: Int
)

data class PedidoResponse(
    val id: Long,
    val estado: String,
    val total: Double,
    val fecha: String
)
