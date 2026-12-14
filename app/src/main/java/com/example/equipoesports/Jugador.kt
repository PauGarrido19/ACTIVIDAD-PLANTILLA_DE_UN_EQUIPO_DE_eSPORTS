package com.example.equipoesports

import kotlinx.serialization.Serializable
import java.util.UUID

// Rutas tipadas para Navigation 3
@Serializable
sealed interface Ruta {
    @Serializable
    data object Plantilla : Ruta

    @Serializable
    data object AltaJugador : Ruta
}

// Modelo de datos del Jugador
data class Jugador(
    val id: String = UUID.randomUUID().toString(),
    val nickname: String,
    val nombreReal: String,
    val rol: String,
    val edad: Int
)