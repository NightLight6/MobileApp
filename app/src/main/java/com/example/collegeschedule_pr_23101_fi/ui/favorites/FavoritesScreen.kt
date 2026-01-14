package com.example.collegeschedule_pr_23101_fi.ui.favorites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.collegeschedule_pr_23101_fi.data.repository.FavoritesManager

@Composable
fun FavoritesScreen(favoritesManager: FavoritesManager, onGroupSelected: (String) -> Unit) {
    var favorites by remember { mutableStateOf(emptySet<String>()) }

    LaunchedEffect(Unit) {
        favorites = favoritesManager.getFavorites()
    }

    if (favorites.isEmpty()) {
        Text(
            "Нет избранных групп",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(16.dp)
        )
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            items(favorites.toList().sorted()) { group ->
                FavoriteGroupCard(group = group, onGroupSelected = onGroupSelected)
            }
        }
    }
}

@Composable
fun FavoriteGroupCard(group: String, onGroupSelected: (String) -> Unit) {
    val specialtyColor = getSpecialtyColor(group)

    Card(
        colors = CardDefaults.cardColors(containerColor = specialtyColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onGroupSelected(group) },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Group,
                contentDescription = "Группа",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = group,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = Color.White,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Перейти к расписанию",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun getSpecialtyColor(group: String): Color {
    return when {
        group.startsWith("ИС") -> Color(0xFF2196F3)
        group.startsWith("БИ") -> Color(0xFF4CAF50)
        group.startsWith("ХИ") -> Color(0xFFFF9800)
        group.startsWith("ФИ") -> Color(0xFF9C27B0)
        group.startsWith("ЭКО") -> Color(0xFF673AB7)
        group.startsWith("ГЕО") -> Color(0xFF009688)
        group.startsWith("ПС") -> Color(0xFF795548)
        group.startsWith("ЮР") -> Color(0xFF3F51B5)
        group.startsWith("ИТ") -> Color(0xFF00BCD4)
        else -> Color(0xFF607D8B)
    }
}