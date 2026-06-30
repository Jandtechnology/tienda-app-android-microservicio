package cl.duoc.tiendaapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.tiendaapp.data.model.ItemCarrito
import cl.duoc.tiendaapp.data.model.ItemPedidoRequest
import cl.duoc.tiendaapp.data.model.PedidoRequest
import cl.duoc.tiendaapp.data.model.Producto
import cl.duoc.tiendaapp.data.repository.TiendaRepository
import kotlinx.coroutines.launch

class TiendaViewModel : ViewModel() {

    private val repository = TiendaRepository()

    var productos by mutableStateOf<List<Producto>>(emptyList())
        private set

    var productoSeleccionado by mutableStateOf<Producto?>(null)
        private set

    var carrito by mutableStateOf<List<ItemCarrito>>(emptyList())
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    fun limpiarMensaje() {
        mensaje = null
    }

    fun cargarProductos() {
        viewModelScope.launch {
            cargando = true
            try {
                productos = repository.listarProductos()
                mensaje = null
            } catch (ex: Exception) {
                mensaje = "No se pudieron cargar los productos. Revisa que el microservicio esté encendido."
            } finally {
                cargando = false
            }
        }
    }

    fun cargarProducto(id: Long) {
        viewModelScope.launch {
            cargando = true
            try {
                productoSeleccionado = repository.obtenerProducto(id)
                mensaje = null
            } catch (ex: Exception) {
                mensaje = "No se pudo cargar el detalle del producto."
            } finally {
                cargando = false
            }
        }
    }

    fun agregarAlCarrito(producto: Producto) {
        val existente = carrito.find { it.producto.id == producto.id }
        carrito = if (existente == null) {
            carrito + ItemCarrito(producto, 1)
        } else {
            carrito.map {
                if (it.producto.id == producto.id) it.copy(cantidad = it.cantidad + 1) else it
            }
        }
        mensaje = "Producto agregado al carrito."
    }

    fun disminuirCantidad(productoId: Long) {
        carrito = carrito.mapNotNull { item ->
            if (item.producto.id == productoId) {
                val nuevaCantidad = item.cantidad - 1
                if (nuevaCantidad <= 0) null else item.copy(cantidad = nuevaCantidad)
            } else {
                item
            }
        }
    }

    fun eliminarDelCarrito(productoId: Long) {
        carrito = carrito.filterNot { it.producto.id == productoId }
    }

    fun totalCarrito(): Double {
        return carrito.sumOf { it.subtotal }
    }

    fun carritoVacio(): Boolean {
        return carrito.isEmpty()
    }

    fun registrarPedido(
        nombre: String,
        correo: String,
        telefono: String,
        direccion: String,
        metodoPago: String,
        onSuccess: () -> Unit
    ) {
        if (nombre.isBlank() || correo.isBlank() || telefono.isBlank() || direccion.isBlank()) {
            mensaje = "Completa todos los campos obligatorios."
            return
        }

        if (carrito.isEmpty()) {
            mensaje = "El carrito está vacío. Agrega al menos un producto."
            return
        }

        val pedido = PedidoRequest(
            nombreCliente = nombre.trim(),
            correoCliente = correo.trim(),
            telefono = telefono.trim(),
            direccion = direccion.trim(),
            metodoPago = metodoPago,
            items = carrito.map { item ->
                ItemPedidoRequest(
                    productoId = item.producto.id,
                    cantidad = item.cantidad
                )
            }
        )

        viewModelScope.launch {
            cargando = true
            try {
                val respuesta = repository.crearPedido(pedido)
                carrito = emptyList()
                cargarProductos()
                mensaje = "Pedido #${respuesta.id} registrado correctamente. Total: \$${respuesta.total.toInt()}"
                onSuccess()
            } catch (ex: Exception) {
                mensaje = "No se pudo registrar el pedido. Revisa datos, stock o conexión."
            } finally {
                cargando = false
            }
        }
    }
}
