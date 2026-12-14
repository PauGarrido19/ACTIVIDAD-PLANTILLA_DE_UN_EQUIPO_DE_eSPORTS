package com.example.equipoesports

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class EquipoUiState(
    val nombreEquipo: String = "Equipo eSports",
    val jugadores: List<Jugador> = emptyList()
)

class EquipoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(EquipoUiState())
    val uiState: StateFlow<EquipoUiState> = _uiState.asStateFlow()

    fun agregarJugador(jugador: Jugador) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                jugadores = estadoActual.jugadores + jugador
            )
        }
    }

    fun eliminarJugador(jugador: Jugador) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                jugadores = estadoActual.jugadores.filter { it.id != jugador.id }
            )
        }
    }
}