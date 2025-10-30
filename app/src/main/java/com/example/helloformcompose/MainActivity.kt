package com.example.helloformcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.saveable.rememberSaveable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HelloForm()
                }
            }
        }
    }
}

@Composable
fun HelloForm() {
    // Estado del nombre (se conserva al rotar)
    var name by rememberSaveable { mutableStateOf("") }

    // Estado del saludo mostrado
    var message by rememberSaveable { mutableStateOf("") }

    // Control del teclado (para ocultarlo)
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Campo de texto
        OutlinedTextField(
            value = name,
            onValueChange = { if (it.length <= 20) name = it }, // Máx 20 caracteres
            label = { Text("Tu nombre") },
            placeholder = { Text("Escribe tu nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            supportingText = { Text("${name.length}/20") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón de saludo
        Button(
            onClick = {
                keyboardController?.hide() // Oculta el teclado
                message = if (name.isBlank()) {
                    "Introduce tu nombre"
                } else {
                    "Hola, $name"
                }
            },
            enabled = name.isNotBlank(), // Solo se habilita si hay texto
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Saludar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Texto de salida
        Text(
            text = message,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHelloForm() {
    MaterialTheme {
        HelloForm()
    }
}
