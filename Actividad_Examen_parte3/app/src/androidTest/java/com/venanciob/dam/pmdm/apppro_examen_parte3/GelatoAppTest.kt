package com.venanciob.dam.pmdm.apppro_examen_parte3

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.printToLog
import com.venanciob.dam.pmdm.apppro_examen_parte3.navigation.GelatoApp
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.GelatoDiAnjiTheme
import com.venanciob.dam.pmdm.apppro_examen_parte3.viewmodel.GelatoViewModel
import org.junit.Rule
import org.junit.Test

class GelatoAppTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun prueba1_contenidoInicialSeMuestraCorrectamente() {
        // PREPARAR
        composeTestRule.setContent {
            GelatoDiAnjiTheme {
                GelatoApp(viewModel = GelatoViewModel())
            }
        }

        // Imprimir árbol semántico en Logcat
        composeTestRule.onRoot().printToLog("ARBOL_GELATO")

        // BUSCAR Y COMPROBAR
        composeTestRule
            .onNodeWithText("¡Bienvenidos a la Heladería Más Dulce!")
            .assertIsDisplayed()
    }

    @Test
    fun prueba2_interaccionYNavegacionADetalle() {
        // PREPARAR
        composeTestRule.setContent {
            GelatoDiAnjiTheme {
                GelatoApp(viewModel = GelatoViewModel())
            }
        }

        // BUSCAR Y ACTUAR: entrar al listado y pulsar un sabor
        composeTestRule.onNodeWithText("Ver vitrina").performClick()
        composeTestRule.onNodeWithText("Chocolate Italiano").performClick()

        // COMPROBAR: estamos en la pantalla de detalle con el sabor elegido
        composeTestRule.onNodeWithText("Ficha del sabor").assertIsDisplayed()
        composeTestRule.onNodeWithText("Chocolate Italiano").assertIsDisplayed()
    }

    @Test
    fun prueba3_volverDesdeDetalleAListadoPorContentDescription() {
        // PREPARAR
        composeTestRule.setContent {
            GelatoDiAnjiTheme {
                GelatoApp(viewModel = GelatoViewModel())
            }
        }

        // BUSCAR Y ACTUAR: navegar a detalle y pulsar botón volver por contentDescription
        composeTestRule.onNodeWithText("Ver vitrina").performClick()
        composeTestRule.onNodeWithText("Fresa").performClick()
        composeTestRule.onNodeWithContentDescription("Volver al listado").performClick()

        // COMPROBAR: vuelve correctamente al listado
        composeTestRule.onNodeWithText("Vitrina Gelato Di Anji").assertIsDisplayed()
    }
}