package com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.venanciob.dam.pmdm.apppro_examen_parte3.model.SaborGelato
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.components.TarjetaSabor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListado(
    saboresState: State<List<SaborGelato>>,
    onSaborClick: (String) -> Unit,
    onAlternarActivo: (String) -> Unit
) {
    // Uso de derivedStateOf (Opción C · Práctica 16)
    val totalDisponibles by remember {
        derivedStateOf { saboresState.value.count { it.activo } }
    }
    val sabores = saboresState.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Vitrina Gelato Di Anji",
                        modifier = Modifier.semantics { heading() }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {
                Text(
                    text = "Disponibles hoy: $totalDisponibles de ${sabores.size}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(items = sabores, key = { it.id }) { sabor ->
                    TarjetaSabor(
                        sabor = sabor,
                        onAbrirDetalle = { onSaborClick(sabor.id) },
                        onAlternarActivo = { onAlternarActivo(sabor.id) }
                    )
                }
            }
        }
    }
}