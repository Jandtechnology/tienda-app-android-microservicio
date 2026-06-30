package cl.duoc.tiendaapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.tiendaapp.data.model.Producto
import cl.duoc.tiendaapp.viewmodel.TiendaViewModel
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import cl.duoc.tiendaapp.R

@Composable
fun CatalogoScreen(
    viewModel: TiendaViewModel,
    onVerDetalle: (Long) -> Unit,
    onIrCarrito: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "MiniMarket App",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(text = "Catálogo de productos")
            }

            Button(onClick = onIrCarrito) {
                Text("Carrito (${viewModel.carrito.size})")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.mensaje?.let {
            Text(text = it, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (viewModel.cargando) {
            CircularProgressIndicator()
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(viewModel.productos) { producto ->
                    ProductoCard(
                        producto = producto,
                        onVerDetalle = { onVerDetalle(producto.id) },
                        onAgregar = { viewModel.agregarAlCarrito(producto) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductoCard(
    producto: Producto,
    onVerDetalle: () -> Unit,
    onAgregar: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = R.drawable.imagen_referencial),
                contentDescription = producto.nombre,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )
                Text(text = "Imagen referencial")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = producto.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = producto.descripcion)
            Text(text = "Categoría: ${producto.categoria}")
            Text(text = "Precio: \$${producto.precio.toInt()}")
            Text(text = "Stock: ${producto.stock}")
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onVerDetalle) {
                    Text("Ver detalle")
                }
                Button(onClick = onAgregar, enabled = producto.stock > 0) {
                    Text("Agregar")
                }
            }
        }
    }

