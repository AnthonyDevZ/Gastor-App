package com.gastor.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import com.gastor.app.ui.theme.*

@Composable
fun LoginPinScreen(navController: NavController) {

    val context = androidx.compose.ui.platform.LocalContext.current
    val savedPin = getSavedPin(context)

    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Box(
            modifier = Modifier
                .size(140.dp)
                .background(BluePrimary.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("🔐", fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Ingresa tu PIN", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Desbloquea tu app",
            color = GrayText,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(30.dp))

        // BOLITAS
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(
                            when {
                                error -> Red
                                index < pin.length -> BluePrimary
                                else -> GrayCircle
                            },
                            CircleShape
                        )
                )
            }
        }

        if (error) {
            Spacer(modifier = Modifier.height(10.dp))
            Text("PIN incorrecto", color = Red)
        }

        Spacer(modifier = Modifier.height(40.dp))

        val numbers = listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9"),
            listOf("", "0", "⌫")
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            numbers.forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { value ->

                        NumpadButton(value) {

                            when {

                                value == "⌫" && pin.isNotEmpty() -> {
                                    pin = pin.dropLast(1)
                                    error = false
                                }

                                value.isNotEmpty() && pin.length < 4 -> {
                                    pin += value
                                    error = false

                                    if (pin.length == 4) {

                                        if (pin == savedPin) {
                                            navController.navigate("home") {
                                                popUpTo("login_pin") { inclusive = true }
                                            }
                                        } else {
                                            error = true
                                            pin = ""
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}