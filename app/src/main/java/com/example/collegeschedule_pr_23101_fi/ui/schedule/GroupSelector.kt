package com.example.collegeschedule_pr_23101_fi.ui.schedule

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
fun GroupSelector(
    allGroups: List<String>,
    onGroupSelected: (String) -> Unit,
    onGroupFavorite: (String) -> Unit,
    favoritesManager: FavoritesManager,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val filtered = if (query.isBlank()) {
        allGroups
    } else {
        allGroups.filter { it.contains(query, ignoreCase = true) }
    }

    Box(modifier = modifier) {
        OutlinedTextField(
            value = query,
            onValueChange = { input ->
                query = input
                expanded = input.isNotBlank()
            },
            label = { Text("Выберите группу") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            singleLine = true
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            filtered.take(8).forEach { group ->
                var isFavorite by remember { mutableStateOf(false) }

                LaunchedEffect(group) {
                    isFavorite = favoritesManager.getFavorites().contains(group)
                }

                DropdownMenuItem(
                    text = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                        ) {
                            Text(group)
                            Spacer(modifier = Modifier.weight(1f))
                            IconButton(
                                onClick = {
                                    onGroupFavorite(group)
                                    // Переключаем состояние локально
                                    isFavorite = !isFavorite
                                },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = if (isFavorite) {
                                        Icons.Default.Favorite
                                    } else {
                                        Icons.Default.FavoriteBorder
                                    },
                                    contentDescription = "Добавить в избранное",
                                    tint = if (isFavorite) {
                                        androidx.compose.ui.graphics.Color.Red
                                    } else {
                                        androidx.compose.ui.graphics.Color.Unspecified
                                    }
                                )
                            }
                        }
                    },
                    onClick = {
                        query = group
                        expanded = false
                        onGroupSelected(group)
                    }
                )
            }
        }
    }
}