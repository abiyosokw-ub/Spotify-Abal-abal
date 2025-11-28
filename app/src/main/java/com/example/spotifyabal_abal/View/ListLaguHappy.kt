package com.example.spotifyabal_abal.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun listLaguHappy (navController: NavController) {
    val BGatas = Color(0xFFFFC374)
    val BGbawah = Color(0xFF9B434B)
    val BiruTombolLagu = Color(0xFFE5E0E8)
    val BiruTombolKembali = Color(0xFF6750A5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BGatas,
                        BGbawah
                    )
                )
            )
            .padding(top = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "☀️ Lagu Mood Happy ☀️",
            color = Color.Black,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 40.dp, top = 30.dp) // Optional:

        )
        Button(
            onClick = {navController.navigate("HappySong1")},
            modifier = Modifier
                .padding(top = 10.dp)
                .width(355.dp)
                .height(75.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombolLagu)

        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopStart // Aligns content to the top-left
            ) {
                Text(
                    text = "Perfect",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "Ed Sheeran",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .padding(top = 32.dp)
                )
            }
        }
        Button(
            onClick = { navController.navigate("HappySong2") },
            modifier = Modifier
                .padding(top = 15.dp)
                .width(355.dp)
                .height(75.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombolLagu)

        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopStart // Aligns content to the top-left
            ) {
                Text(
                    text = "What Makes You Beautiful",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "One Direction",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .padding(top = 32.dp)
                )
            }

        }
        Button(
            onClick = { navController.navigate("HappySong3")},
            modifier = Modifier
                .padding(top = 15.dp)
                .width(355.dp)
                .height(75.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombolLagu)

        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopStart // Aligns content to the top-left
            ) {
                Text(
                    text = "Dynamite",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "BTS",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .padding(top = 32.dp)
                )
            }
        }
        Button(
            onClick = {navController.navigate("Menu")},
            modifier = Modifier
                .padding(top = 30.dp)
                .width(355.dp)
                .height(40.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombolKembali)
        )
        {
            Text(
                text = "🔙 Kembali",
                color = Color.White
            )
        }
    }
}
