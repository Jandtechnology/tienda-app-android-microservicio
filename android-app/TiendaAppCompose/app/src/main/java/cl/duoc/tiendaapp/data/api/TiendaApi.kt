package cl.duoc.tiendaapp.data.api

import cl.duoc.tiendaapp.data.model.PedidoRequest
import cl.duoc.tiendaapp.data.model.PedidoResponse
import cl.duoc.tiendaapp.data.model.Producto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface TiendaApi {

    @GET("api/productos")
    suspend fun listarProductos(): List<Producto>

    @GET("api/productos/{id}")
    suspend fun obtenerProducto(@Path("id") id: Long): Producto

    @POST("api/pedidos")
    suspend fun crearPedido(@Body pedido: PedidoRequest): PedidoResponse
}
