package com.example.clone.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PantallaPrincipal() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp)
    ) {

        //  HEADER
        Text(
            text = "Hola",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        Text(
            text = "Bienvenida a tu app",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(20.dp))

        //  SALDO
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = PurplePrimary),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {

                Text(
                    text = "Saldo disponible",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextOnPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$ 1.200.000",
                    style = MaterialTheme.typography.headlineLarge,
                    color = TextOnPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // ACCIONES
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BotonAccion("Enviar")
            BotonAccion("Recargar")
            BotonAccion("Retirar")
        }

        Spacer(modifier = Modifier.height(30.dp))

        //  OPCIONES
        Text(
            text = "Otras opciones",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        OpcionItem("Ver movimientos")
        OpcionItem("Pagar servicios")
        OpcionItem("Transferencias")
    }
}

@Composable
fun BotonAccion(texto: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier.size(90.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = texto,
                style = MaterialTheme.typography.labelLarge,
                color = PurplePrimary
            )
        }
    }
}

@Composable
fun OpcionItem(texto: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Text(
            text = texto,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary
        )
    }
}