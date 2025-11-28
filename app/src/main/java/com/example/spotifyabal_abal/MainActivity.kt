package com.example.spotifyabal_abal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.spotifyabal_abal.View.Happy
import com.example.spotifyabal_abal.View.HappyS1
import com.example.spotifyabal_abal.View.HappyS2
import com.example.spotifyabal_abal.View.HappyS3
import com.example.spotifyabal_abal.View.HomeSp
import com.example.spotifyabal_abal.View.Sad
import com.example.spotifyabal_abal.View.SadS1
import com.example.spotifyabal_abal.View.SadS2
import com.example.spotifyabal_abal.View.SadS3
import com.example.spotifyabal_abal.View.listLaguHappy
import com.example.spotifyabal_abal.View.listLaguSad
import com.example.spotifyabal_abal.ui.theme.SpotifyAbalabalTheme
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            navigation()
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun navigation() {
    val navController = rememberAnimatedNavController()
    AnimatedNavHost(navController = navController, startDestination = "Menu") {
        composable("Menu") { HomeSp(navController) }
        composable("HappyPage") { Happy(navController) }
        composable("SadPage") { Sad(navController) }
        composable("ListLaguHappy") { listLaguHappy(navController) }
        composable("ListLaguSad") { listLaguSad(navController) }
        composable(
            "SadSong1",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { SadS1(navController) }
        composable(
            "SadSong2",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { SadS2(navController) }
        composable(
            "SadSong3",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { SadS3(navController) }
        composable(
            "HappySong1",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { HappyS1(navController) }
        composable(
            "HappySong2",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { HappyS2(navController) }
        composable(
            "HappySong3",
            enterTransition = { slideInHorizontally(initialOffsetX = { 1500 }, animationSpec = tween(800)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { 1500 }, animationSpec = tween(800)) }
        ) { HappyS3(navController) }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SpotifyAbalabalTheme {
        Greeting("Android")
    }
}