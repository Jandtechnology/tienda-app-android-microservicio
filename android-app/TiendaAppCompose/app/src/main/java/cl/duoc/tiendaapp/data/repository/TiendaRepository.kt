package cl.duoc.tiendaapp.data.repository

import cl.duoc.tiendaapp.data.model.PedidoRequest
import cl.duoc.tiendaapp.data.network.RetrofitClient

class TiendaRepository {
    private val api = RetrofitClient.api

    suspend fun listarProductos() = api.listarProductos()

    suspend fun obtenerProducto(id: Long) = api.obtenerProducto(id)

    suspend fun crearPedido(pedido: PedidoRequest) = api.crearPedido(pedido)
}
