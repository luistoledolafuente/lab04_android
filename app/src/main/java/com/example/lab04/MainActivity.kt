package com.example.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab04.ui.theme.Lab04Theme
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.CheckCircle
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab04Theme { // <- ¡Y este!
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Usamos una LazyColumn para mostrar ambas actividades
                    LazyColumn(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(32.dp)
                    ) {
                        item {
                            RegistrationForm()
                        }
                        item {
                            Divider(modifier = Modifier.padding(vertical = 16.dp))
                        }
                        item {
                            StateComparison()
                        }
                    }
                }
            }
        }
    }
}

// ------------------- Actividad 01: Registro Rápido -------------------

@Composable
fun RegistrationForm() {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var isSubscribed by rememberSaveable { mutableStateOf(false) }
    var result by rememberSaveable { mutableStateOf("-") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("🧾 Registro rápido", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        // Componente reutilizable para el campo de texto
        LabelAndField(
            label = "NOMBRE",
            value = name,
            onValueChange = { name = it },
            placeholder = "Ingresa tu nombre"
        )

        LabelAndField(
            label = "CORREO",
            value = email,
            onValueChange = { email = it },
            placeholder = "ejemplo@correo.com"
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = "Suscripción", tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Suscribirme al boletín", modifier = Modifier.weight(1f))
            Switch(checked = isSubscribed, onCheckedChange = { isSubscribed = it })
        }

        Button(
            onClick = {
                result = "Nombre: $name\nCorreo: $email\nSuscrito: ${if (isSubscribed) "Sí" else "No"}"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }

        // Panel de resultado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEADDFF))
                .border(1.dp, Color.Gray)
                .padding(16.dp)
        ) {
            Text("RESULTADO", fontWeight = FontWeight.Bold)
            Text(result)
        }
    }
}

// Componente reutilizable como pide el laboratorio
@Composable
fun LabelAndField(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ------------------- Actividad 02: Comparando Estados -------------------

@Composable
fun StateComparison() {
    var ephemeralCount by remember { mutableIntStateOf(0) }
    var persistentCount by rememberSaveable { mutableIntStateOf(0) }
    var areCountersLocked by rememberSaveable { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("🔢 Comparando estados", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        // Contador con remember
        CounterRow(
            label = "Ephemeral (remember):",
            count = ephemeralCount,
            onIncrement = { ephemeralCount++ },
            isEnabled = !areCountersLocked
        )

        // Contador con rememberSaveable
        CounterRow(
            label = "Persistente (rememberSaveable):",
            count = persistentCount,
            onIncrement = { persistentCount++ },
            isEnabled = !areCountersLocked
        )

        Text("🔁 Rota la pantalla y observa qué contador se reinicia.", color = Color.Gray)

        // Botón de bloqueo
        Button(
            onClick = { areCountersLocked = !areCountersLocked },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (areCountersLocked) Color.Gray else MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(if (areCountersLocked) Icons.Default.LockOpen else Icons.Default.Block, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (areCountersLocked) "Desbloquear" else "Bloquear")
        }

        if (areCountersLocked) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Block, contentDescription = "Bloqueado", tint = Color.Red)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Contador bloqueado", color = Color.Red)
            }
        }
    }
}

// Componente reutilizable para las filas de los contadores
@Composable
fun CounterRow(label: String, count: Int, onIncrement: () -> Unit, isEnabled: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("$label: $count", fontSize = 18.sp)
        Button(onClick = onIncrement, enabled = isEnabled) {
            Text("+1")
        }
    }
}

// ------------------- Previews -------------------
@Preview(showBackground = true, name = "Actividad 1: Formulario")
@Composable
fun RegistrationFormPreview() {
    Lab04Theme {
        RegistrationForm()
    }
}

@Preview(showBackground = true, name = "Actividad 2: Contadores")
@Composable
fun StateComparisonPreview() {
    Lab04Theme {
        StateComparison()
    }
}