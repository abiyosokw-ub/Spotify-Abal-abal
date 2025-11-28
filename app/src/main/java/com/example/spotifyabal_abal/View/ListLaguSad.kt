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
fun listLaguSad (navController: NavController) {
    val BiruMudaBG = Color(0xFF253A57)
    val BiruTuaBG = Color(0xFF141E30)
    val BiruTombolLagu = Color(0xFF2E2E47)
    val BiruTombolKembali = Color(0xFF395A97)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BiruMudaBG,
                        BiruTuaBG
                    )
                )
            )
            .padding(top = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "🌕 Lagu Mood Sad 🌑",
            color = Color(0xFFE3F2FD),
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp) // Optional:

        )
        Button(
            onClick = {navController.navigate("SadSong1")},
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
                    text = "Take Me Back to the Night We Met",
                    color = Color(0xFFE3F2FD),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "Lord Huron",
                    color = Color.LightGray,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .padding(top = 32.dp)
                )
            }
        }
        Button(
            onClick = { navController.navigate("SadSong2") },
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
                    text = "Who Knows",
                    color = Color(0xFFE3F2FD),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "Daniel Caesar",
                    color = Color.LightGray,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .padding(top = 32.dp)
                )
            }

        }
        Button(
            onClick = { navController.navigate("SadSong3") },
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
                    text = "Let Down",
                    color = Color(0xFFE3F2FD),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 12.dp)
                )
                Text(
                    text = "Radiohead",
                    color = Color.LightGray,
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
            Text("🔙 Kembali")
        }
    }
}