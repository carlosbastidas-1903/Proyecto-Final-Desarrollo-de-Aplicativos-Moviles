package com.example.veterinariamanager.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.veterinariamanager.data.remote.RetrofitClient
import com.example.veterinariamanager.model.PostModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ReportesUiState {
    data object Cargando : ReportesUiState
    data class Exito(val reportes: List<PostModel>) : ReportesUiState
    data class Error(val mensaje: String) : ReportesUiState
}

class ReportesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ReportesUiState>(ReportesUiState.Cargando)
    val uiState: StateFlow<ReportesUiState> = _uiState.asStateFlow()

    var enviandoReporte by mutableStateOf(false)
        private set

    var mensajePost by mutableStateOf<String?>(null)
        private set

    private val reportesBaseEspanol = listOf(
        "Control de Vacunación Anual" to "Paciente canino en óptimo estado general. Se aplica refuerzo polivalente y desparasitación interna sin reacciones adversas.",
        "Seguimiento Postoperatorio" to "Evolución favorable tras esterilización. Herida limpia, sin signos de inflamación y con buen apetito reportado por el propietario.",
        "Consulta Dermatológica" to "Se observa leve irritación cutánea en zona dorsal. Se indica baño medicado semanal y control en 15 días.",
        "Chequeo Geriátrico Felino" to "Exámenes de sangre dentro de rangos normales. Se recomienda dieta renal preventiva e hidratación constante.",
        "Urgencia Digestiva Leve" to "Cuadro resuelto tras hidratación y dieta blanda por 48 horas. Signos vitales estables al momento del alta.",
        "Profilaxis Dental Completa" to "Limpieza ultrasónica realizada con éxito. Encías sanas y sin piezas dentales comprometidas."
    )

    init {
        obtenerReportes()
    }

    fun obtenerReportes() {
        viewModelScope.launch {
            _uiState.value = ReportesUiState.Cargando
            try {
                val listaRemota = RetrofitClient.apiService.obtenerReportes()
                val reportesEnEspanol = listaRemota.take(15).mapIndexed { index, post ->
                    val (tituloEs, cuerpoEs) = reportesBaseEspanol[index % reportesBaseEspanol.size]
                    post.copy(
                        title = "$tituloEs — Caso #${post.id}",
                        body = cuerpoEs
                    )
                }
                _uiState.value = ReportesUiState.Exito(reportesEnEspanol)
            } catch (e: Exception) {
                _uiState.value = ReportesUiState.Error(
                    "No se pudo conectar con el servidor: ${e.localizedMessage ?: "Verifica tu conexión a internet"}"
                )
            }
        }
    }

    fun publicarReporte(titulo: String, descripcion: String) {
        val tituloLimpio = titulo.trim()
        val descLimpia = descripcion.trim()
        if (tituloLimpio.isBlank() || descLimpia.isBlank()) return

        viewModelScope.launch {
            enviandoReporte = true
            mensajePost = null
            try {
                val peticion = PostModel(
                    userId = 1,
                    title = tituloLimpio,
                    body = descLimpia
                )
                val respuesta = RetrofitClient.apiService.crearReporte(peticion)

                val estadoActual = _uiState.value
                if (estadoActual is ReportesUiState.Exito) {
                    _uiState.value = ReportesUiState.Exito(
                        listOf(respuesta) + estadoActual.reportes
                    )
                }
                mensajePost = "Reporte registrado correctamente (Folio #${respuesta.id})"
            } catch (e: Exception) {
                mensajePost = "No se pudo enviar el reporte: ${e.localizedMessage}"
            } finally {
                enviandoReporte = false
            }
        }
    }

    fun limpiarMensajePost() {
        mensajePost = null
    }
}