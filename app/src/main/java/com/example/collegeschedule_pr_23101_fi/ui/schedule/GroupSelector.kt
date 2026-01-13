package com.example.collegeschedule_pr_23101_fi.ui.schedule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GroupSelector(
    allGroups: List<String>,
    onGroupSelected: (String) -> Unit,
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
                DropdownMenuItem(
                    text = { Text(group) },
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