package com.example.equipoesports

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.equipoesports.ui.theme.EquipoEsportsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EquipoEsportsTheme {
                val equipoViewModel: EquipoViewModel = viewModel()
                val uiState by equipoViewModel.uiState.collectAsState()

                val backStack = remember { mutableStateListOf<Ruta>(Ruta.Plantilla) }

                NavDisplay(
                    backStack = backStack,
                    modifier = Modifier.fillMaxSize(),
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    },
                    entryProvider = entryProvider {
                        entry<Ruta.Plantilla> {
                            PlantillaScreen(
                                nombreEquipo = uiState.nombreEquipo,
                                jugadores = uiState.jugadores,
                                onIrAAlta = {
                                    if (backStack.lastOrNull() != Ruta.AltaJugador) {
                                        backStack.add(Ruta.AltaJugador)
                                    }
                                },
                                onEliminarJugador = { jugador ->
                                    equipoViewModel.eliminarJugador(jugador)
                                }
                            )
                        }

                        entry<Ruta.AltaJugador> {
                            AltaJugadorScreen(
                                onGuardar = { nuevoJugador ->
                                    equipoViewModel.agregarJugador(nuevoJugador)
                                    if (backStack.size > 1) {
                                        backStack.removeLastOrNull()
                                    }
                                },
                                onCancelar = {
                                    if (backStack.size > 1) {
                                        backStack.removeLastOrNull()
                                    }
                                }
                            )
                        }
                    }
                )
            }
        }
    }
}