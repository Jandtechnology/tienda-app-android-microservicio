package cl.duoc.tiendaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.tiendaapp.viewmodel.TiendaViewModel
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import cl.duoc.tiendaapp.R

@Composable
fun DetalleProductoScreen(
    productoId: Long,
    viewModel: TiendaViewModel,
    onVolver: () -> Unit,
    onIrCarrito: () -> Unit
) {
    LaunchedEffect(productoId) {
        viewModel.cargarProducto(productoId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Detalle del producto",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.cargando) {
            CircularProgressIndicator()
        } else {
            val producto = viewModel.productoSeleccionado
            if (producto == null) {
                Text("Producto no encontrado.")
            } else {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.imagen_referencial),
                            contentDescription = producto.nombre,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                            contentScale = ContentScale.Crop
                        )
                            Text(text = "Imagen referencial del producto")
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(producto.nombre, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(producto.descripcion)
                        Text("Categoría: ${producto.categoria}")
                        Text("Precio: \$${producto.precio.toInt()}")
                        Text("Stock disponible: ${producto.stock}")
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = onVolver) {
                                Text("Volver")
                            }
                            Button(
                                onClick = {
                                    viewModel.agregarAlCarrito(producto)
                                    onIrCarrito()
                                },
                                enabled = producto.stock > 0
                            ) {
                                Text("Agregar al carrito")
                            }
                        }
                    }
                }
            }
        }
    }
