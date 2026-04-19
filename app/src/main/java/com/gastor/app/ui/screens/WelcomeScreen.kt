package com.gastor.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.Image
import com.gastor.app.R
import com.gastor.app.ui.theme.*

@Composable
fun WelcomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // LOGO
        Image(
            painter = painterResource(id = R.drawable.gastor_logo),
            contentDescription = "Logo",
            modifier = Modifier.size(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Bienvenido",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tu compañero inteligente para gestionar gastos",
            fontSize = 16.sp,
            color = GrayText
        )

        Spacer(modifier = Modifier.height(24.dp))

        // CARDS
        InfoCard(
            title = "Control total",
            description = "Visualiza tus gastos en tiempo real",
            color = BluePastel
        )

        InfoCard(
            title = "Alertas inteligentes",
            description = "Te avisamos de gastos inusuales",
            color = GreenPastel
        )

        InfoCard(
            title = "Seguridad máxima",
            description = "Tus datos están protegidos",
            color = OrangePastel
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("create_pin")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = BluePrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp),
            shape = RoundedCornerShape(40.dp)
        ) {
            Text(
                text = "Configurar acceso seguro",
                color = Color.White,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    description: String,
    color: Color
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ICONO
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(color, RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {

                Text(
                    text = title,
                    fontSize = 19.sp,
                    color = Color.Black

                )

                Text(
                    text = description,
                    fontSize = 15.sp,
                    color = GrayText
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewWelcome() {
    WelcomeScreen(navController = rememberNavController())
}