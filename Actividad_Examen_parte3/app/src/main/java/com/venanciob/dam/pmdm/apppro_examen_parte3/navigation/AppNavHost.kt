package com.venanciob.dam.pmdm.apppro_examen_parte3.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.screens.PantallaDetalle
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.screens.PantallaInicio
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.screens.PantallaListado
import com.venanciob.dam.pmdm.apppro_examen_parte3.viewmodel.GelatoViewModel

object Rutas {
    const val INICIO = "inicio"
    const val LISTADO = "listado"
    const val DETALLE = "detalle/{id}"

    fun detalle(id: String) = "detalle/$id"
}

@Composable
fun GelatoApp(viewModel: GelatoViewModel = viewModel()) {
    val navController = rememberNavController()
    AppNavHost(
        navController = navController,
        viewModel = viewModel
    )
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    viewModel: GelatoViewModel
) {
    val saboresState = viewModel.sabores.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.INICIO
    ) {
        composable(Rutas.INICIO) {
            PantallaInicio(
                onEntrar = { navController.navigate(Rutas.LISTADO) }
            )
        }

        composable(Rutas.LISTADO) {
            PantallaListado(
                saboresState = saboresState,
                onSaborClick = { id -> navController.navigate(Rutas.detalle(id)) },
                onAlternarActivo = { id -> viewModel.alternarDisponibilidad(id) }
            )
        }

        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            val sabor = saboresState.value.find { it.id == id }

            PantallaDetalle(
                sabor = sabor,
                onAlternarActivo = { if (id != null) viewModel.alternarDisponibilidad(id) },
                onVolver = { navController.popBackStack() }
            )
        }
    }
}