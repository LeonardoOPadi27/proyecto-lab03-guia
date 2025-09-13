package com.example.lab03

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// OutlinedTextField
// Descripción: Campo de texto con borde. Ideal para formularios.
// Atributos: label (texto guía), fillMaxWidth (ocupa ancho), padding externo.

@Preview(showBackground = true)
@Composable
fun DemoOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Nombre") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    )
}


// Card
// Descripción: Tarjeta Material para agrupar contenido relacionado.
// Atributos: ElevatedCard (relieve) + padding interno en Column.

@Preview(showBackground = true)
@Composable
fun DemoCard() {
    ElevatedCard(modifier = Modifier.padding(12.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Título")
            Spacer(Modifier.height(8.dp))
            Text("Contenido de la tarjeta")
        }
    }
}


// Checkbox + RadioButton + Switch
// Descripción: Controles de selección binaria y opción única.
// Atributos: estados locales con remember; cada uno actualiza su propio estado.

@Preview(showBackground = true)
@Composable
fun DemoChecksRadiosSwitch() {
    var checked by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(true) }
    var active by remember { mutableStateOf(true) }
    Column(Modifier.padding(12.dp)) {
        Row { Checkbox(checked, { checked = it }); Spacer(Modifier.width(8.dp)); Text("Checkbox") }
        Row { RadioButton(selected, {
            val it = false
            selected = it
        }); Spacer(Modifier.width(8.dp)); Text("Radio") }
        Row { Switch(active, { active = it }); Spacer(Modifier.width(8.dp)); Text("Switch") }
    }
}


// Slider
// Descripción: Control deslizante para seleccionar un valor continuo [0..1].
// Atributos: estado 'value' y lectura con formato para mostrarlo.

@Preview(showBackground = true)
@Composable
fun DemoSlider() {
    var value by remember { mutableStateOf(0.3f) }
    Column(Modifier.padding(12.dp)) {
        Slider(value = value, onValueChange = { value = it })
        Text("Valor: ${"%.2f".format(value)}")
    }
}


// Progress Indicators (Circular & Linear)
// Descripción: Indicadores de progreso indeterminado/determinado.
// Atributos: LinearProgressIndicator con progress fijo a modo de ejemplo.

@Preview(showBackground = true)
@Composable
fun DemoProgress() {
    Column(Modifier.padding(12.dp)) {
        CircularProgressIndicator()
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(progress = 0.6f)
    }
}



// Descripción: Iconos vectoriales (Material) e imagen de recursos.
// Atributos: uso de Icons.Default y painterResource.

@Preview(showBackground = true)
@Composable
fun DemoIconImage() {
    Column(Modifier.padding(12.dp)) {
        Icon(Icons.Filled.Favorite, contentDescription = null)
        Spacer(Modifier.height(8.dp))
        Image(painter = painterResource(id = R.drawable.androidparty), contentDescription = null)
    }
}


// AlertDialog
// Descripción: Diálogo modal para confirmar/cancelar acciones.
// Atributos: onDismissRequest, confirmButton y dismissButton.

@Preview(showBackground = true)
@Composable
fun DemoAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            confirmButton = { TextButton({ open = false }) { Text("OK") } },
            dismissButton = { TextButton({ open = false }) { Text("Cancelar") } },
            title = { Text("Título") },
            text = { Text("Contenido del diálogo.") }
        )
    }
}


// NavigationBar
// Descripción: Barra inferior para navegar entre secciones principales.
// Atributos: NavigationBarItem con estado 'selected' para item activo.

@Preview(showBackground = true, widthDp = 360)
@Composable
fun DemoBottomNavigation() {
    NavigationBar {
        NavigationBarItem(selected = true,  onClick = {}, icon = { Icon(Icons.Filled.Home, null) },      label = { Text("Home") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) },  label = { Text("Fav") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Settings, null) },  label = { Text("Settings") })
    }
}


// Divider + Snackbar (estático para preview)
// Descripción: Separador visual y aviso tipo "toast persistente".
// Atributos: Snackbar con contenido de texto simple.

@Preview(showBackground = true)
@Composable
fun DemoDividerSnackbar() {
    Column(Modifier.padding(12.dp)) {
        Text("Arriba")
        Divider()
        Text("Abajo")
        Spacer(Modifier.height(8.dp))
        Snackbar { Text("Mensaje de ejemplo") }
    }
}
