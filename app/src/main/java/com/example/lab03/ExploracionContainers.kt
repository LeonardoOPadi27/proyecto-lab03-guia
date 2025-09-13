package com.example.lab03

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.*        // Box, Row, Column, etc.
import androidx.compose.foundation.lazy.*         // LazyColumn, LazyRow
import androidx.compose.foundation.lazy.grid.*    // LazyVerticalGrid, GridCells
import androidx.compose.material3.*               // Material3, AssistChip, Scaffold, etc.
import androidx.compose.ui.Alignment              // Alignment.Center, etc.
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// ======================
// LazyColumn
// Descripción: Lista vertical eficiente (solo compone lo visible).
// Atributos que uso: height(180.dp) para limitar alto, contentPadding para márgenes internos,
// y Arrangement.spacedBy(8.dp) para separación entre ítems.
// ======================
@Preview(showBackground = true)
@Composable
fun DemoLazyColumn() {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(12.dp)
    ) {
        items((1..5).toList()) { i -> Text("Item #$i") }
    }
}


// LazyRow
// Descripción: Carrusel horizontal eficiente.
// Atributos: spacedBy para separación y contentPadding para margen interno.
// Aquí uso AssistChip como ítems de ejemplo.

@Preview(showBackground = true)
@Composable
fun DemoLazyRow() {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(12.dp)
    ) {
        items((1..5).toList()) { i ->
            AssistChip(onClick = {}, label = { Text("Chip $i") })
        }
    }
}


// LazyVerticalGrid (Grid)
// Descripción y Atributos: Rejilla vertical con N columnas fijas
//  GridCells.Fixed(3), spacing horizontal/vertical con spacedBy,
// y tarjetas simples para visualizar celdas.

@Preview(showBackground = true)
@Composable
fun DemoGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .height(160.dp)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items((1..9).toList()) { i ->
            ElevatedCard {
                Box(
                    modifier = Modifier
                        .height(40.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) { Text("C$i") }
            }
        }
    }
}


// Scaffold + TopAppBar + FAB
// Descripción: Estructura base de pantalla con barra superior y botón flotante.
// Atributos: CenterAlignedTopAppBar para título centrado y FloatingActionButton como acción primaria.

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun DemoScaffold() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Scaffold Demo") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) { Text("+") }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding) // Respeta el padding que deja el top bar
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Contenido", fontSize = 20.sp, fontWeight = FontWeight.Medium)
        }
    }
}


// Surface
// Descripción: Contenedor Material con elevación/tonos para destacar secciones.
// Atributos: tonalElevation y shadowElevation (relieve visual).

@Preview(showBackground = true)
@Composable
fun DemoSurface() {
    Surface(
        tonalElevation = 4.dp,
        shadowElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(12.dp)
    ) {
        Box(contentAlignment = Alignment.Center) { Text("Surface con elevación") }
    }
}


// FlowRow (Experimental)
// Descripción: Diseña “chips/etiquetas” que fluyen a la siguiente línea automáticamente.
// Atributos: spacedBy para separación entre chips, padding externo para respirar.

@OptIn(ExperimentalLayoutApi::class)
@Preview(showBackground = true)
@Composable
fun DemoFlowRow() {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(8) { AssistChip(onClick = {}, label = { Text("Etiqueta $it") }) }
    }
}