package com.venanciob.dam.pmdm.apppro_examen_parte3.viewmodel

import androidx.lifecycle.ViewModel
import com.venanciob.dam.pmdm.apppro_examen_parte3.model.SaborGelato
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GelatoViewModel : ViewModel() {

    private val _sabores = MutableStateFlow(
        listOf(
            SaborGelato("1", "Chocolate Italiano", "Cacao intenso y textura cremosa artesanal.", true),
            SaborGelato("2", "Fresa", "Elaborado con fresas naturales de temporada.", true),
            SaborGelato("3", "Oreo", "Base láctea con trozos crujientes de galleta.", true),
            SaborGelato("4", "Limón", "Sorbete refrescante con zumo de limón natural.", true),
            SaborGelato("5", "Nata", "Receta clásica de leche fresca y nata montada.", false),
            SaborGelato("6", "Mango", "Sabor tropical suave elaborado con fruta madura.", true)
        )
    )
    val sabores: StateFlow<List<SaborGelato>> = _sabores.asStateFlow()

    fun alternarDisponibilidad(id: String) {
        _sabores.update { lista ->
            lista.map { sabor ->
                if (sabor.id == id) sabor.copy(activo = !sabor.activo) else sabor
            }
        }
    }
}