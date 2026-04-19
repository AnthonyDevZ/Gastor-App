package com.gastor.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.gastor.app.ui.theme.*

@Composable
fun BiometricScreen(navController: NavController) {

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
                .background(BluePrimary.copy(alpha = 0.1f), shape = RoundedCornerShape(100.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("🆔", fontSize = 42.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "¿Activar acceso con huella digital?",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Accede más rápido y de forma segura usando tu huella digital en lugar de ingresar el PIN cada vez.",
            color = GrayText,
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        // CARD
        Card(
            colors = CardDefaults.cardColors(containerColor = GreenPastel),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.Start
            ) {

                Text("✓ Acceso instantáneo", fontSize = 18.sp, color = GrayText)
                Spacer(modifier = Modifier.height(6.dp))

                Text("✓ Mayor seguridad", fontSize = 18.sp, color = GrayText)
                Spacer(modifier = Modifier.height(6.dp))

                Text("✓ Siempre puedes usar tu PIN", fontSize = 18.sp, color = GrayText)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
        ) {
            Text(" Activar Biometría ➜", color = Color.White, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp),
            shape = RoundedCornerShape(40.dp)
        ) {
            Text(" Omitir por ahora", color = GrayText, fontSize = 20.sp)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewBiometricScreen() {
    BiometricScreen(navController = rememberNavController())
}