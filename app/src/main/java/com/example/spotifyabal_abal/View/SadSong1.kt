package com.example.spotifyabal_abal.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun SadS1(navController: NavController) {

    val BgAtas = Color(0xFF253A57)
    val BgBawah = Color(0xFF141E30)

    val KartuBg = Color(0xFF2E2E47)
    val TombolBiruTua = Color(0xFF395A97)
    val TextColor = Color(0xFFE3F2FD)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(BgAtas, BgBawah))
            )
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🎵 Detail Lagu",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE3F2FD)
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = KartuBg),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .width(355.dp)
                .padding(bottom = 30.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Take Me Back to the Night We Met",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE3F2FD)
                )

                Text(
                    text = "Lord Huron",
                    fontSize = 16.sp,
                    color = TextColor,
                    modifier = Modifier.padding(top = 5.dp)
                )

                Text(
                    text = "Mood: Sad",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFE3F2FD),
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Text(
                    text = "Deskripsi:\nLagu ini cocok didengarkan saat sedang merasa rindu dengan masa lalu, gagal move on, atau saat suasana hati sedang buruk.",
                    fontSize = 14.sp,
                    color = TextColor,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(TombolBiruTua),
            shape = RoundedCornerShape(45),
            modifier = Modifier
                .width(355.dp)
                .height(40.dp)
        ) {
            Text(
                text = "🔙 Kembali",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewDetailSong() {
    SadS1(navController = rememberNavController())
}