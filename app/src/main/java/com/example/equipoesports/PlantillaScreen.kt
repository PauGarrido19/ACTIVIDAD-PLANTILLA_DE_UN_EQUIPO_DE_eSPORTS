package com.example.equipoesports

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlantillaScreen(
    nombreEquipo: String,
    jugadores: List<Jugador>,
    onIrAAlta: () -> Unit,
    onEliminarJugador: (Jugador) -> Unit
) {
    var jugadorAEliminar by remember { mutableStateOf<Jugador?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = nombreEquipo, fontWeight = FontWeight.Bold)
                        Text(
                            text = "Integrantes: ${jugadores.size}",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onIrAAlta,
                icon = { Icon(Icons.Default.Add, contentDescription = "Añadir jugador") },
                text = { Text("Añadir jugador") }
            )
        }
    ) { padding ->
        if (jugadores.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "La plantilla está vacía.\nPulsa «Añadir jugador» para crear el primer jugador.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = jugadores, key = { it.id }) { jugador ->
                    TarjetaJugador(
                        jugador = jugador,
                        onEliminar = { jugadorAEliminar = jugador }
                    )
                }
            }
        }

        if (jugadorAEliminar != null) {
            AlertDialog(
                onDismissRequest = { jugadorAEliminar = null },
                title = { Text(text = "Eliminar jugador") },
                text = {
                    Text(text = "¿Estás seguro de que deseas eliminar a ${jugadorAEliminar?.nickname}?")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            jugadorAEliminar?.let { onEliminarJugador(it) }
                            jugadorAEliminar = null
                        }
                    ) {
                        Text(text = "Eliminar", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { jugadorAEliminar = null }) {
                        Text(text = "Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
private fun TarjetaJugador(
    jugador: Jugador,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = jugador.nickname,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${jugador.nombreReal} • ${jugador.edad} años",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                AssistChip(
                    onClick = {},
                    label = { Text(jugador.rol) }
                )
            }
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar jugador",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}