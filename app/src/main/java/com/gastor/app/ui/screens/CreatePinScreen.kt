package com.gastor.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import com.gastor.app.ui.theme.*


@Composable
fun CreatePinScreen(navController: NavController) {

    var pin by remember { mutableStateOf("") }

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
            text = "Crear PIN de seguridad",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Crea un pin de 4 dígitos",
            color = GrayText,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        // BOLITAS
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(
                            if (index < pin.length) BluePrimary else GrayCircle,
                            CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // NUMPAD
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
                                }

                                value.isNotEmpty() && pin.length < 4 -> {
                                    pin += value

                                    if (pin.length == 4) {
                                        navController.navigate("confirm_pin/$pin")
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

@Composable
fun NumpadButton(
    value: String,
    onClick: () -> Unit
) {

    var pressed by remember { mutableStateOf(false) }

    LaunchedEffect(pressed) {
        if (pressed) {
            delay(100)
            pressed = false
        }
    }

    Box(
        modifier = Modifier
            .size(100.dp)
            .background(
                if (pressed) BluePrimary else Color.White,
                RoundedCornerShape(20.dp)
            )
            .clickable {
                pressed = true
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value,
            fontSize = 26.sp,
            color = if (pressed) Color.White else Color.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCreatePinScreen() {
    CreatePinScreen(navController = rememberNavController())
}