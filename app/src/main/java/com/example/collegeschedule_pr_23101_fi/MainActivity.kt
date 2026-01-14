package com.example.collegeschedule_pr_23101_fi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.collegeschedule_pr_23101_fi.data.api.ScheduleApi
import com.example.collegeschedule_pr_23101_fi.data.repository.FavoritesManager
import com.example.collegeschedule_pr_23101_fi.data.repository.ScheduleRepository
import com.example.collegeschedule_pr_23101_fi.theme.CollegeSchedulePr23101fiTheme
import com.example.collegeschedule_pr_23101_fi.ui.favorites.FavoritesScreen
import com.example.collegeschedule_pr_23101_fi.ui.schedule.ScheduleScreen
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val favoritesManager = FavoritesManager(this)
        setContent {
            CollegeSchedulePr23101fiTheme {
                MainApp(favoritesManager)
            }
        }
    }
}

@Composable
fun MainApp(favoritesManager: FavoritesManager) {
    val navController = rememberNavController()
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    val retrofit = remember {
        Retrofit.Builder()
            .baseUrl("http://10.0.2.2:5291/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api = remember { retrofit.create(ScheduleApi::class.java) }
    val repository = remember { ScheduleRepository(api) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                AppDestinations.entries.forEach { dest ->
                    NavigationBarItem(
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label = { Text(dest.label) },
                        selected = false,
                        onClick = {
                            navController.navigate(when (dest) {
                                AppDestinations.HOME -> "home"
                                AppDestinations.FAVORITES -> "favorites"
                                AppDestinations.PROFILE -> "profile"
                            }) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                            currentDestination = dest
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                ScheduleScreen(favoritesManager = favoritesManager)
            }
            composable("favorites") {
                FavoritesScreen(
                    favoritesManager = favoritesManager,
                    onGroupSelected = { group ->
                        navController.navigate("schedule/$group") {
                            popUpTo("home") { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable("profile") {
                Text("Профиль студента")
            }
            composable("schedule/{groupName}") { backStackEntry ->
                val groupName = backStackEntry.arguments?.getString("groupName") ?: "ИС-12"
                ScheduleScreen(favoritesManager = favoritesManager, initialGroup = groupName)
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    FAVORITES("Favorites", Icons.Default.Favorite),
    PROFILE("Profile", Icons.Default.AccountBox),
}