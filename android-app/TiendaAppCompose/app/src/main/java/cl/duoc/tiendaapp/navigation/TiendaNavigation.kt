package cl.duoc.tiendaapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cl.duoc.tiendaapp.ui.screens.CarritoScreen
import cl.duoc.tiendaapp.ui.screens.CatalogoScreen
import cl.duoc.tiendaapp.ui.screens.DetalleProductoScreen
import cl.duoc.tiendaapp.ui.screens.FormularioCompraScreen
import cl.duoc.tiendaapp.viewmodel.TiendaViewModel

object Rutas {
    const val CATALOGO = "catalogo"
    const val DETALLE = "detalle/{productoId}"
    const val CARRITO = "carrito"
    const val FORMULARIO = "formulario"

    fun detalle(productoId: Long): String = "detalle/$productoId"
}

@Composable
fun TiendaNavigation(viewModel: TiendaViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.CATALOGO
    ) {
        composable(Rutas.CATALOGO) {
            CatalogoScreen(
                viewModel = viewModel,
                onVerDetalle = { productoId -> navController.navigate(Rutas.detalle(productoId)) },
                onIrCarrito = { navController.navigate(Rutas.CARRITO) }
            )
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("productoId") { type = NavType.LongType })
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getLong("productoId") ?: 0L
            DetalleProductoScreen(
                productoId = productoId,
                viewModel = viewModel,
                onVolver = { navController.popBackStack() },
                onIrCarrito = { navController.navigate(Rutas.CARRITO) }
            )
        }

        composable(Rutas.CARRITO) {
            CarritoScreen(
                viewModel = viewModel,
                onVolver = { navController.popBackStack() },
                onFinalizarCompra = { navController.navigate(Rutas.FORMULARIO) }
            )
        }

        composable(Rutas.FORMULARIO) {
            FormularioCompraScreen(
                viewModel = viewModel,
                onVolver = { navController.popBackStack() },
                onPedidoRegistrado = {
                    navController.navigate(Rutas.CATALOGO) {
                        popUpTo(Rutas.CATALOGO) { inclusive = false }
                    }
                }
            )
        }
    }
}
