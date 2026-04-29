package com.example.practica2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica2.ui.theme.Practica2Theme

// Clase principal de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica2Theme {

                PantallaBotones()
            }
        }
    }
}

// Función principal donde se dibuja la interfaz
@Composable
fun PantallaBotones() {
    var mostrarDialogo by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        // BOTÓN 1: Acción simple
        Button(
            onClick = {
                println("Botón presionado")
            },
            modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho
        ) {
            Text("Botón simple")
        }
        Spacer(modifier = Modifier.height(20.dp))

        // BOTÓN 2: Mostrar alerta
        Button(
            onClick = {
                mostrarDialogo = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mostrar alerta")
        }
        if (mostrarDialogo) {
            // Ventana emergente (alerta)
            AlertDialog(
                onDismissRequest = {
                    mostrarDialogo = false
                },
                title = {
                    Text("Alerta")
                },
                text = {
                    Text("Este es un mensaje importante")
                },
                confirmButton = {
                    Button(
                        onClick = {
                            mostrarDialogo = false
                        }
                    ) {
                        Text("Aceptar")
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla() {
    Practica2Theme {
        PantallaBotones()
    }
}