package com.example.veterinariamanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.veterinariamanager.data.local.AppDatabase
import com.example.veterinariamanager.model.PacienteEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PacienteViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).pacienteDao()

    val pacientes: StateFlow<List<PacienteEntity>> = dao.obtenerTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun guardarPaciente(nombre: String, especie: String, edad: String, documento: String) {
        val nombreLimpio = nombre.trim()
        val especieLimpia = especie.trim()
        val edadLimpia = edad.trim()
        val documentoLimpio = documento.trim()

        if (nombreLimpio.isBlank() || especieLimpia.isBlank() ||
            edadLimpia.isBlank() || documentoLimpio.isBlank()
        ) {
            return
        }

        viewModelScope.launch {
            val nuevoPaciente = PacienteEntity(
                nombre = nombreLimpio,
                especie = especieLimpia,
                edad = edadLimpia,
                documento = documentoLimpio
            )
            dao.insertar(nuevoPaciente)
        }
    }

    fun eliminarPaciente(paciente: PacienteEntity) {
        viewModelScope.launch {
            dao.eliminar(paciente)
        }
    }
}