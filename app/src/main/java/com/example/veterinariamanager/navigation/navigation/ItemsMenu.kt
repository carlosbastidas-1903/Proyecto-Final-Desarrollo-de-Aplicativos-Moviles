package com.example.veterinariamanager.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class ItemsMenu(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
) {
    data object Sensores : ItemsMenu("sensores", "Monitoreo", Icons.Default.Favorite)
    data object Pacientes : ItemsMenu("pacientes", "Pacientes", Icons.Default.Home)
    data object Reportes : ItemsMenu("reportes", "Reportes", Icons.Default.DateRange)
}