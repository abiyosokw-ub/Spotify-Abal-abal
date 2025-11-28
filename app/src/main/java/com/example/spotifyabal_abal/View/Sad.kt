package com.example.spotifyabal_abal.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


//@Preview
@Composable
fun Sad(navController: NavController) {

    val Kuning = Color(0xFF99CCF7)
    val BiruTombol = Color(0xFF110078)
    val OrangeTombol = Color(0xFF110078)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Kuning)
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(185.dp))

        Text(
            text = "Pilih Mood Kamu 🎧",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { navController.navigate("HappyPage") },
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombol),
            shape = RoundedCornerShape(50),
            modifier = Modifier.fillMaxWidth().height(55.dp)
        ) {
            Text("😊 Happy", fontSize = 16.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("Menu")},
            colors = ButtonDefaults.buttonColors(containerColor = BiruTombol),
            shape = RoundedCornerShape(50),
            modifier = Modifier.fillMaxWidth().height(55.dp)
        ) {
            Text("😢 Sad", fontSize = 16.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Mood kamu: Sad 🎵",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = { navController.navigate("ListLaguSad")},
            colors = ButtonDefaults.buttonColors(containerColor = OrangeTombol),
            shape = RoundedCornerShape(50),
            modifier = Modifier.fillMaxWidth().height(55.dp)
        ) {
            Text("Masuk ke Lagu Sad 🎶", fontSize = 14.sp, color = Color.White)
        }
    }
}