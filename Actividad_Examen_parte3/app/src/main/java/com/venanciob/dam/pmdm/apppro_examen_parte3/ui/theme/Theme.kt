package com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = AnjiBrown,
    onPrimary = AnjiWhite,
    primaryContainer = AnjiMint,
    onPrimaryContainer = AnjiTextDark,
    secondary = AnjiPink,
    onSecondary = AnjiTextDark,
    secondaryContainer = Color(0xFFFFE4F0),
    onSecondaryContainer = AnjiBrownDark,
    tertiary = AnjiMint,
    onTertiary = AnjiTextDark,
    background = AnjiCream,
    onBackground = AnjiTextDark,
    surface = AnjiWhite,
    onSurface = AnjiTextDark,
    surfaceVariant = Color(0xFFF5ECE6),
    onSurfaceVariant = AnjiGray
)

private val DarkColorScheme = darkColorScheme(
    primary = AnjiPink,
    onPrimary = AnjiBrownDark,
    primaryContainer = AnjiBrown,
    onPrimaryContainer = AnjiCream,
    secondary = AnjiMint,
    onSecondary = AnjiTextDark,
    secondaryContainer = AnjiMintDark,
    onSecondaryContainer = AnjiMint,
    background = AnjiSurfaceDark,
    onBackground = AnjiCream,
    surface = Color(0xFF29201C),
    onSurface = AnjiCream,
    surfaceVariant = Color(0xFF3A2D27),
    onSurfaceVariant = Color(0xFFD6C8C0)
)

@Composable
fun GelatoDiAnjiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}