package com.example.equipoesports

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AltaJugadorScreen(
    onGuardar: (Jugador) -> Unit,
    onCancelar: () -> Unit
) {
    var nickname by remember { mutableStateOf("") }
    var nombreReal by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("") }
    var edadTexto by remember { mutableStateOf("") }

    var errorNickname by remember { mutableStateOf<String?>(null) }
    var errorNombre by remember { mutableStateOf<String?>(null) }
    var errorRol by remember { mutableStateOf<String?>(null) }
    var errorEdad by remember { mutableStateOf<String?>(null) }

    fun validarYGuardar() {
        val edadInt = edadTexto.toIntOrNull()

        errorNickname = if (nickname.isBlank()) "El nickname es obligatorio" else null
        errorNombre = if (nombreReal.isBlank()) "El nombre real es obligatorio" else null
        errorRol = if (rol.isBlank()) "El rol es obligatorio" else null
        errorEdad = when {
            edadTexto.isBlank() -> "La edad es obligatoria"
            edadInt == null || edadInt !in 14..99 -> "Introduce una edad válida (14-99)"
            else -> null
        }

        val esValido = errorNickname == null &&
                errorNombre == null &&
                errorRol == null &&
                errorEdad == null

        if (esValido && edadInt != null) {
            onGuardar(
                Jugador(
                    nickname = nickname.trim(),
                    nombreReal = nombreReal.trim(),
                    rol = rol.trim(),
                    edad = edadInt
                )
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alta de jugador") },
                navigationIcon = {
                    IconButton(onClick = onCancelar) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nickname,
                onValueChange = {
                    nickname = it
                    errorNickname = null
                },
                label = { Text("Nickname *") },
                isError = errorNickname != null,
                supportingText = { errorNickname?.let { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = nombreReal,
                onValueChange = {
                    nombreReal = it
                    errorNombre = null
                },
                label = { Text("Nombre real *") },
                isError = errorNombre != null,
                supportingText = { errorNombre?.let { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = rol,
                onValueChange = {
                    rol = it
                    errorRol = null
                },
                label = { Text("Rol / Posición *") },
                isError = errorRol != null,
                supportingText = { errorRol?.let { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = edadTexto,
                onValueChange = {
                    edadTexto = it
                    errorEdad = null
                },
                label = { Text("Edad *") },
                isError = errorEdad != null,
                supportingText = { errorEdad?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancelar,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancelar")
                }

                Button(
                    onClick = ::validarYGuardar,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Guardar")
                }
            }
        }
    }
}