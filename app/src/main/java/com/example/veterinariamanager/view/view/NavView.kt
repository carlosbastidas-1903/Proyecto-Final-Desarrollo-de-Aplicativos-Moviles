package com.example.veterinariamanager.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.veterinariamanager.navigation.ItemsMenu
import com.example.veterinariamanager.viewmodel.PacienteViewModel
import com.example.veterinariamanager.viewmodel.ReportesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavView() {
    val navController = rememberNavController()

    val pacienteViewModel: PacienteViewModel = viewModel()
    val reportesViewModel: ReportesViewModel = viewModel()

    val navegacionItems = listOf(
        ItemsMenu.Sensores,
        ItemsMenu.Pacientes,
        ItemsMenu.Reportes
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Veterinaria Manager") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val rutaActual = navBackStackEntry?.destination?.route

                navegacionItems.forEach { item ->
                    NavigationBarItem(
                        selected = rutaActual == item.ruta,
                        onClick = {
                            navController.navigate(item.ruta) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(imageVector = item.icono, contentDescription = item.titulo) },
                        label = { Text(item.titulo) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ItemsMenu.Sensores.ruta,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(ItemsMenu.Sensores.ruta) {
                PantallaSensoresView()
            }
            composable(ItemsMenu.Pacientes.ruta) {
                PantallaPacientesView(viewModel = pacienteViewModel)
            }
            composable(ItemsMenu.Reportes.ruta) {
                PantallaReportesView(viewModel = reportesViewModel)
            }
        }
    }
}