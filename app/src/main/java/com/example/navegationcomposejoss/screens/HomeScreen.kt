package com.example.navegationcomposejoss.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.navegationcomposejoss.R

@Composable
fun HomeScreen(navController: NavController) {

    val title = "Interstellar"

    val shortDesc =
        "Una épica historia de ciencia ficción sobre un grupo de exploradores que viajan a través de un agujero de gusano en el espacio para asegurar la supervivencia de la humanidad."

    val fullDesc =
        "Interstellar es una película dirigida por Christopher Nolan. Narra la historia de un futuro donde la Tierra está en peligro..." +
                " Un grupo de astronautas viaja a través de un agujero de gusano en busca de un nuevo hogar para la humanidad, explorando conceptos de tiempo, gravedad y amor."

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1B2A)) // 🔵 fondo azul oscuro
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Image(
                painter = painterResource(id = R.drawable.interstellar),
                contentDescription = "Poster de Interstellar",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Text(
                text = shortDesc,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                color = Color.White
            )

            Button(
                onClick = {
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("title", title)

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("fullDesc", fullDesc)

                    navController.navigate("detail")
                }
            ) {
                Text("Ver más")
            }
        }
    }
}