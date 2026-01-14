package com.example.collegeschedule_pr_23101_fi.ui.favorites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.collegeschedule_pr_23101_fi.data.repository.FavoritesManager

@Composable
fun FavoritesScreen(
    favoritesManager: FavoritesManager,
    onGroupSelected: (String) -> Unit
) {
    var favorites by remember { mutableStateOf(emptySet<String>()) }

    LaunchedEffect(Unit) {
        favorites = favoritesManager.getFavorites()
    }

    if (favorites.isEmpty()) {
        Text("Нет избранных групп", modifier = Modifier.padding(16.dp))
    } else {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            favorites.toList().sorted().forEach { group ->
                Text(
                    text = group,
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                        .clickable { onGroupSelected(group) }
                )
            }
        }
    }
}