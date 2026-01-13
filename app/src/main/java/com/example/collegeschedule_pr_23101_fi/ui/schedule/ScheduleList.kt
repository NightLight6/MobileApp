package com.example.collegeschedule_pr_23101_fi.ui.schedule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.collegeschedule_pr_23101_fi.data.dto.ScheduleByDateDto

@Composable
fun ScheduleList(data: List<ScheduleByDateDto>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(data) { day ->
            Text(
                "${day.lessonDate} (${day.weekday})",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
            )
            if (day.lessons.isEmpty()) {
                Text(
                    "Информация отсутствует",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 16.dp, bottom = 16.dp)
                )
            } else {
                day.lessons.forEach { lesson ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                "Пара ${lesson.lessonNumber} (${lesson.time})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            lesson.groupParts.forEach { (part, info) ->
                                if (info != null) {
                                    val buildingTint = when (info.building) {
                                        "Главный корпус" -> Color(0xFFE0E0E0)
                                        "Корпус Б" -> Color(0xFFEEEEEE)
                                        "Корпус В" -> Color(0xFFF5F5F5)
                                        else -> Color.White
                                    }

                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = buildingTint),
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    ) {
                                        Column(Modifier.padding(8.dp)) {
                                            Text(info.subject, fontWeight = FontWeight.Medium)
                                            Text("${info.teacher} — ${info.teacherPosition}")
                                            Text("Ауд. ${info.classroom}, ${info.building}")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}