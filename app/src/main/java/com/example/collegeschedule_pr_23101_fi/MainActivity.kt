package com.example.collegeschedule_pr_23101_fi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.collegeschedule_pr_23101_fi.data.api.ScheduleApi
import com.example.collegeschedule_pr_23101_fi.data.repository.ScheduleRepository
import com.example.collegeschedule_pr_23101_fi.ui.schedule.ScheduleScreen
import com.example.collegeschedule_pr_23101_fi.ui.theme.CollegeSchedulePr23101fiTheme
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CollegeSchedulePr23101fiTheme {
                CollegeScheduleApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun CollegeScheduleApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    val retrofit = remember {
        Retrofit.Builder()
            .baseUrl("http://10.0.2.2:5291/") // Адрес локального сервера
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api = remember { retrofit.create(ScheduleApi::class.java) }
    val repository = remember { ScheduleRepository(api) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach { dest ->
                NavigationSuiteScaffold().Item(
                    icon = { Icon(dest.icon, contentDescription = dest.label) },
                    label = { Text(dest.label) },
                    selected = dest == currentDestination,
                    onClick = { currentDestination = dest }
                )
            }
        }
    ) { innerPadding ->
        Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
            when (currentDestination) {
                AppDestinations.HOME -> ScheduleScreen(repository)
                AppDestinations.FAVORITES -> Text("Избранные группы", modifier = Modifier.padding(padding))
                AppDestinations.PROFILE -> Text("Профиль студента", modifier = Modifier.padding(padding))
            }
        }
    }
}
)
enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    FAVORITES("Favorites", Icons.Default.Favorite),
    PROFILE("Profile", Icons.Default.AccountBox),
}