package cl.duoc.tiendaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.tiendaapp.viewmodel.TiendaViewModel

@Composable
fun CarritoScreen(
    viewModel: TiendaViewModel,
    onVolver: () -> Unit,
    onFinalizarCompra: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Carrito de compras",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.carrito.isEmpty()) {
            Text("El carrito está vacío.")
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(onClick = onVolver) {
                Text("Volver al catálogo")
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.carrito) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(item.producto.nombre, fontWeight = FontWeight.Bold)
                            Text("Cantidad: ${item.cantidad}")
                            Text("Precio: \$${item.producto.precio.toInt()}")
                            Text("Subtotal: \$${item.subtotal.toInt()}")
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { viewModel.disminuirCantidad(item.producto.id) }) {
                                    Text("-")
                                }
                                Button(onClick = { viewModel.agregarAlCarrito(item.producto) }) {
                                    Text("+")
                                }
                                OutlinedButton(onClick = { viewModel.eliminarDelCarrito(item.producto.id) }) {
                                    Text("Eliminar")
                                }
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total: \$${viewModel.totalCarrito().toInt()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onVolver) {
                    Text("Seguir comprando")
                }
                Button(onClick = onFinalizarCompra) {
                    Text("Finalizar compra")
                }
            }
        }
    }
}
