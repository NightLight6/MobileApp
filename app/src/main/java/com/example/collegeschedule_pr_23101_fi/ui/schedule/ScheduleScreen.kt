package com.example.collegeschedule_pr_23101_fi.ui.schedule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.collegeschedule_pr_23101_fi.data.api.RetrofitInstance
import com.example.collegeschedule_pr_23101_fi.data.dto.ScheduleByDateDto
import com.example.collegeschedule_pr_23101_fi.data.repository.FavoritesManager
import com.example.collegeschedule_pr_23101_fi.utils.getWeekDateRange
import kotlinx.coroutines.launch

@Composable
fun ScheduleScreen(favoritesManager: FavoritesManager, initialGroup: String = "ИС-12") {
    var schedule by remember { mutableStateOf<List<ScheduleByDateDto>>(emptyList()) }
    var groups by remember { mutableStateOf<List<String>>(emptyList()) }
    var selectedGroup by remember { mutableStateOf(initialGroup) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    // Загрузка списка групп
    LaunchedEffect(Unit) {
        try {
            groups = RetrofitInstance.api.getGroups()
        } catch (e: Exception) {
            error = "Не удалось загрузить группы"
        }
    }

    // Проверка, в избранном ли текущая группа
    LaunchedEffect(selectedGroup) {
        isFavorite = favoritesManager.getFavorites().contains(selectedGroup)
    }

    // Загрузка расписания
    LaunchedEffect(selectedGroup) {
        if (selectedGroup.isBlank()) return@LaunchedEffect
        loading = true
        val (start, end) = getWeekDateRange()
        try {
            schedule = RetrofitInstance.api.getSchedule(selectedGroup, start, end)
        } catch (e: Exception) {
            error = e.message ?: "Ошибка загрузки"
        } finally {
            loading = false
        }
    }

    when {
        loading && schedule.isEmpty() -> CircularProgressIndicator()
        error != null -> Text("Ошибка: $error")
        else -> Column(modifier = Modifier.fillMaxSize()) {
            Row {
                GroupSelector(
                    allGroups = groups,
                    onGroupSelected = { selectedGroup = it },
                    onGroupFavorite = { group ->
                        scope.launch {
                            if (favoritesManager.getFavorites().contains(group)) {
                                favoritesManager.removeFromFavorites(group)
                            } else {
                                favoritesManager.addToFavorites(group)
                            }
                        }
                    },
                    favoritesManager = favoritesManager
                )
                IconButton(onClick = {
                    scope.launch {
                        if (isFavorite) {
                            favoritesManager.removeFromFavorites(selectedGroup)
                        } else {
                            favoritesManager.addToFavorites(selectedGroup)
                        }
                        isFavorite = !isFavorite
                    }
                }) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.Favorite,
                        contentDescription = "Избранное"
                    )
                }
            }
            ScheduleList(schedule, selectedGroup = selectedGroup)
        }
    }
}