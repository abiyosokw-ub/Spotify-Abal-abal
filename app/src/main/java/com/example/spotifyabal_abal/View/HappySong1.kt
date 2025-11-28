package com.example.spotifyabal_abal.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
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
fun HappyS1(navController: NavController) {

    val BgAtas = Color(0xFFFCB05F)      // Oranye muda
    val BgBawah = Color(0xFF7E3D46)     // Merah bata
    val KartuBg = Color(0xFFEDE7F6)     // Card ungu muda
    val TombolUngu = Color(0xFF6750A5)  // Tombol ungu
    val TextColor = Color(0xFF000000)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(BgAtas, BgBawah)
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
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Perfect",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Text(
                    text = "Ed Sheeran",
                    fontSize = 16.sp,
                    color = TextColor,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Text(
                    text = "Mood: Happy",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Text(
                    text = "Deskripsi:\nLagu ini cocok didengarkan momen romantis bersama pasangan, seperti kencan, acara pernikahan, atau sekadar mengenang momen-momen manis.",
                    fontSize = 14.sp,
                    color = TextColor,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Button(
            onClick = { navController.navigate("ListLaguHappy") },
            colors = ButtonDefaults.buttonColors(TombolUngu),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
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
fun DetailSongPreview() {
    val nav = rememberNavController()
    HappyS1(navController = nav)
}