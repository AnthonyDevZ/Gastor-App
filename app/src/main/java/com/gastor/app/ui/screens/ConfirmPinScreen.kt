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
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.gastor.app.ui.theme.*

fun savePin(context: android.content.Context, pin: String) {
    val prefs = context.getSharedPreferences("gastor_prefs", android.content.Context.MODE_PRIVATE)
    prefs.edit().putString("user_pin", pin).apply()
}
fun getSavedPin(context: android.content.Context): String? {
    val prefs = context.getSharedPreferences("gastor_prefs", android.content.Context.MODE_PRIVATE)
    return prefs.getString("user_pin", null)
}
@Preview(showBackground = true)
@Composable
fun PreviewConfirmPinError() {
    ConfirmPinScreen(
        navController = rememberNavController(),
        originalPin = "0000"
    )
}
@Composable
fun ConfirmPinScreen(
    navController: NavController,
    originalPin: String
) {

    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // ICONO
        Box(
            modifier = Modifier
                .size(140.dp)
                .background(BluePrimary.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("🔒", fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Confirmar PIN",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ingresa nuevamente tu PIN de 4 dígitos",
            color = GrayText,
            fontSize = 22.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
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
            Text(
                text = "Los PIN no coinciden",
                color = Red
            )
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

                                        if (pin == originalPin) {
                                            savePin(context, pin)
                                            navController.navigate("biometric") {
                                                popUpTo("create_pin") { inclusive = true }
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
