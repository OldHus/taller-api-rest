package co.edu.unal.rickandmorty.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object Colores {
    val Fondo = Color(0xFF0F1A2E)
    val Panel = Color(0xFF172640)
    val Panel2 = Color(0xFF1F3358)
    val Linea = Color(0xFF2C4470)
    val Texto = Color(0xFFF2F6FB)
    val Suave = Color(0xFF9FB2CC)
    val Vivo = Color(0xFF4ADE80)
    val Muerto = Color(0xFFFF6B5B)
    val Terminal = Color(0xFF0A1322)
    val Oscuro = Color(0xFF0B1424)
}

@Composable
fun TallerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Colores.Vivo,
            onPrimary = Colores.Oscuro,
            background = Colores.Fondo,
            onBackground = Colores.Texto,
            surface = Colores.Panel,
            onSurface = Colores.Texto,
            surfaceVariant = Colores.Panel2,
            onSurfaceVariant = Colores.Suave
        ),
        content = content
    )
}