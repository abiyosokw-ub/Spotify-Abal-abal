package com.example.spotifyabal_abal.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun HappyS2(navController: NavController) {

    val BgAtas = Color(0xFFFCB05F)   // Oranye Muda
    val BgBawah = Color(0xFF7E3D46)  // Merah Bata
    val KartuBg = Color(0xFFEDE7F6)  // Putih Ungu (Card)
    val TombolUngu = Color(0xFF6750A5) // Ungu tombol
    val Text = Color(0xFF000000)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(BgAtas, BgBawah)
                )
            )
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🎵 Detail Lagu",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = KartuBg),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 30.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("What Makes You Beautiful", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text("One Direction", fontSize = 16.sp, color = Text, modifier = Modifier.padding(top = 4.dp))
                Text("Mood: Happy", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black, modifier = Modifier.padding(vertical = 16.dp))

                Text(
                    text = "Deskripsi:\nLagu ini cocok didengarkan saat kamu ingin meningkatkan semangat, terutama di pagi hari.",
                    fontSize = 14.sp,
                    color = Text,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Button(
            onClick = { navController.navigate("ListLaguHappy") },
            colors = ButtonDefaults.buttonColors(containerColor = TombolUngu),
            shape = RoundedCornerShape(50),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text(text = "🔙 Kembali", fontSize = 16.sp, color = Color.White)
        }

    }
}