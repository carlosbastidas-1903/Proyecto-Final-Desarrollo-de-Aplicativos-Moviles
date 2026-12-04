package com.example.veterinariamanager.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = VioletaPrincipalDark,
    onPrimary = SobreVioletaDark,
    primaryContainer = ContenedorVioletaDark,
    onPrimaryContainer = SobreContenedorVioletaDark,
    secondary = OrquideaSecundarioDark,
    secondaryContainer = ContenedorOrquideaDark,
    onSecondaryContainer = SobreContenedorOrquideaDark,
    tertiary = CiruelaTerciarioDark,
    background = FondoObsidianaDark,
    surface = FondoObsidianaDark,
    surfaceContainerLow = TarjetaObsidianaDark
)

private val LightColorScheme = lightColorScheme(
    primary = VioletaPrincipalLight,
    onPrimary = SobreVioletaLight,
    primaryContainer = ContenedorVioletaLight,
    onPrimaryContainer = SobreContenedorVioletaLight,
    secondary = OrquideaSecundarioLight,
    secondaryContainer = ContenedorOrquideaLight,
    onSecondaryContainer = SobreContenedorOrquideaLight,
    tertiary = CiruelaTerciarioLight,
    background = FondoLavandaLight,
    surface = FondoLavandaLight,
    surfaceContainerLow = TarjetaLavandaLight,
    onBackground = Color(0xFF1C1826),
    onSurface = Color(0xFF1C1826)
)

@Composable
fun VeterinariaManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}