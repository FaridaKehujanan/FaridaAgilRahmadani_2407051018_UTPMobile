package com.example.faridaagilrahmadani_2407051018_utpmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.faridaagilrahmadani_2407051018_utpmobile.ui.theme.FaridaAgilRahmadani_2407051018_UTPMOBILETheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FaridaAgilRahmadani_2407051018_UTPMOBILETheme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            ActivityList(navController)
        }

        composable("detail/{nama}") { backStackEntry ->
            val nama = backStackEntry.arguments?.getString("nama")
            val activity = ActivitySource.dummyActivity.find {
                it.nama == nama
            }
            if (activity != null) {
                DetailScreen(activity = activity, navController = navController, isFullScreen = true)
            }
        }

        composable("input") {
            InputScreen(navController)
        }
    }
}