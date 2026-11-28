# Gelato Di Anji · App Compose Pro

## Aplicación
Aplicación Android en Kotlin y Jetpack Compose para consultar los sabores de la vitrina de **Gelato Di Anji**, ver la ficha de cada helado y marcar en tiempo real si está disponible o agotado.

## Estructura
- `model/SaborGelato.kt`: modelo de datos con `id`, `titulo`, `descripcion` y `activo`.
- `viewmodel/GelatoViewModel.kt`: gestiona la lista de sabores y su cambio de estado.
- `navigation/AppNavHost.kt`: centraliza el `NavController` y los destinos pasando callbacks a las pantallas.
- `ui/components/TarjetaSabor.kt`: componente reutilizable para cada sabor.
- `ui/screens/`: `PantallaInicio`, `PantallaListado` y `PantallaDetalle`.
- `ui/theme/`: paleta corporativa de Gelato Di Anji en Material 3.

## Práctica 16 (Opción C)
Se ha implementado gestión de estado con `ViewModel`, `MutableStateFlow` privado, `StateFlow` público y `collectAsStateWithLifecycle()`. Además, se emplea `derivedStateOf` en `PantallaListado` para recalcular el contador de sabores disponibles solo cuando cambia el estado. Se eligió esta opción porque permite compartir el estado de disponibilidad entre Listado y Detalle de forma reactiva.

## Navegación
Utiliza Navigation Compose con tres destinos:
1. `inicio`: pantalla de bienvenida con logotipo e ilustración de la heladería.
2. `listado`: vitrina con `LazyColumn` y contador de sabores disponibles.
3. `detalle/{id}`: ficha del sabor seleccionado con botón de retorno mediante `popBackStack()`.

## Accesibilidad
- Objetivos táctiles mínimos de `48.dp` en botones, tarjetas y filas activables.
- `contentDescription` en iconos significativos (`"Volver al listado"`, `"Logo de Gelato Di Anji"`).
- `contentDescription = null` en la ilustración decorativa de portada.
- `heading()` en encabezados de pantalla.
- `onClickLabel` en tarjetas para indicar la acción concreta.
- `Modifier.toggleable` con `Role.Checkbox` y `stateDescription` (`"Disponible en vitrina"` / `"Agotado"`).
- `semantics(mergeDescendants = true)` en el bloque de texto de cada tarjeta.

## Pruebas (`src/androidTest/GelatoAppTest.kt`)
1. `prueba1_contenidoInicialSeMuestraCorrectamente`: imprime el árbol semántico con `printToLog()` y verifica el texto de bienvenida.
2. `prueba2_interaccionYNavegacionADetalle`: navega al listado, pulsa "Chocolate Italiano" y comprueba que se abre su ficha de detalle.
3. `prueba3_volverDesdeDetalleAListadoPorContentDescription`: accede a "Fresa", localiza el botón atrás por su `contentDescription` y comprueba el regreso al listado.
# Uso de Inteligencia Artificial

1. **Herramienta utilizada:** Gemini.
2. **Partes en las que se ha utilizado:** 
 configuración de Navigation Compose, implementación de criterios de accesibilidad y plantilla de pruebas de IU y la redaccion de este mismo documento README. 
