package com.example.lab03

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GreetingCard_RowButtons() {
    Box(                                     // Box nos deja apilar elementos
        modifier = Modifier.fillMaxSize()
    ) {
        // Fondo con la imagen
        Image(
            painter = painterResource(id = R.drawable.androidparty), // cambia por tu imagen de fondo
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),       // ocupa toda la pantalla
            contentScale = ContentScale.Crop         //recorta/ajusta la imagen al tamaño
        )

        // Contenido principal encima del fondo
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Welcome to the Course!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black                  // importante: texto negro para contraste
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Hello, Student!",
                fontSize = 20.sp,
                color =     Color.Black
            )

            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { /* aceptar */ },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text("Accept")
                }

                Button(
                    onClick = { /* rechazar */ },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text("Decline")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGreetingCardWithBackground() {
    GreetingCard_RowButtons()
}
