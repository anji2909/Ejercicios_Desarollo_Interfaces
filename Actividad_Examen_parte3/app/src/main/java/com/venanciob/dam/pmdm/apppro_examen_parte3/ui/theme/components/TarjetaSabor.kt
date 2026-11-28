package com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.venanciob.dam.pmdm.apppro_examen_parte3.model.SaborGelato

@Composable
fun TarjetaSabor(
    sabor: SaborGelato,
    onAbrirDetalle: () -> Unit,
    onAlternarActivo: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (sabor.activo) {
        MaterialTheme.colorScheme.surface
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Zona superior pulsable: abre el detalle
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .clickable(onClickLabel = "Ver detalle de ${sabor.titulo}") {
                        onAbrirDetalle()
                    }
                    .semantics(mergeDescendants = true) {}
                    .padding(16.dp)
            ) {
                Text(
                    text = sabor.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = sabor.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider()

            // Zona inferior: fila completa toggleable (Interacción natural + Accesibilidad)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .toggleable(
                        value = sabor.activo,
                        role = Role.Checkbox,
                        onValueChange = { onAlternarActivo() }
                    )
                    .semantics {
                        stateDescription = if (sabor.activo) {
                            "Disponible en vitrina"
                        } else {
                            "Agotado"
                        }
                    }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (sabor.activo) "Disponible en vitrina" else "Agotado",
                    style = MaterialTheme.typography.labelLarge
                )
                Checkbox(
                    checked = sabor.activo,
                    onCheckedChange = null // Controlado por toda la fila
                )
            }
        }
    }
}