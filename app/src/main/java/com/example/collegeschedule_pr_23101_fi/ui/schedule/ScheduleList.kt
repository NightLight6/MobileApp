package com.example.collegeschedule_pr_23101_fi.ui.schedule

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.collegeschedule_pr_23101_fi.R
import com.example.collegeschedule_pr_23101_fi.data.dto.LessonGroupPart
import com.example.collegeschedule_pr_23101_fi.data.dto.ScheduleByDateDto
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ScheduleList(data: List<ScheduleByDateDto>, selectedGroup: String) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(data) { day ->
            val dateStr = try {
                val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
                val date = formatter.parse(day.lessonDate)
                SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(date)
            } catch (e: Exception) {
                day.lessonDate
            }

            Text(
                "$selectedGroup — $dateStr (${day.weekday})",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(12.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (day.lessons.isEmpty()) {
                Text(
                    "Информация отсутствует",
                    style = MaterialTheme.typography.bodyLarge,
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
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp
                            )
                            lesson.groupParts.forEach { (groupPart, info) ->
                                if (info != null) {
                                    val buildingTint = when (info.building) {
                                        "Главный корпус" -> Color(0xFFE0E0E0)
                                        "Учебный корпус №2" -> Color(0xFFEEEEEE)
                                        "Лабораторный корпус" -> Color(0xFFF5F5F5)
                                        "Спортивный корпус" -> Color(0xFFE8F5E9)
                                        "Библиотечный центр" -> Color(0xFFFFF3E0)
                                        "Институт ИТ" -> Color(0xFFE3F2FD)
                                        "Физический корпус" -> Color(0xFFEFEBE9)
                                        "Корпус инженерии" -> Color(0xFFE8F5E9)
                                        "Корпус Экономики" -> Color(0xFFFFF3E0)
                                        "Корпус Психологии" -> Color(0xFFE3F2FD)
                                        else -> Color.White
                                    }

                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = buildingTint),
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    ) {
                                        Column(Modifier.padding(8.dp)) {
                                            Row {
                                                Image(
                                                    painter = getSubjectIcon(info.subject),
                                                    contentDescription = "Предмет",
                                                    modifier = Modifier.size(24.dp)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Column {
                                                    Text(
                                                        "${info.subject} (${getGroupPartLabel(groupPart)})",
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                    Text("${info.teacher} — ${info.teacherPosition}")
                                                    Row {
                                                        Text("Ауд. ${info.classroom}, ${info.building}", fontSize = 12.sp)
                                                        Spacer(modifier = Modifier.width(4.dp))
                                                        Image(
                                                            painter = getBuildingIcon(info.building),
                                                            contentDescription = "Корпус",
                                                            modifier = Modifier.size(20.dp)
                                                        )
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
        }
    }
}

@Composable
fun getGroupPartLabel(groupPart: LessonGroupPart?): String {
    return when (groupPart) {
        LessonGroupPart.FULL -> "FULL"
        LessonGroupPart.SUB1 -> "SUB1"
        LessonGroupPart.SUB2 -> "SUB2"
        else -> "FULL"
    }
}

@Composable
fun getSubjectIcon(subject: String): androidx.compose.ui.graphics.painter.Painter {
    return when (subject.lowercase()) {
        "английский язык" -> painterResource(id = R.drawable.ic_english_language)
        "математика" -> painterResource(id = R.drawable.ic_mathematics)
        "физика" -> painterResource(id = R.drawable.ic_physics)
        "химия" -> painterResource(id = R.drawable.ic_chemistry)
        "биология" -> painterResource(id = R.drawable.ic_biology)
        "информатика" -> painterResource(id = R.drawable.ic_informatics)
        "программирование" -> painterResource(id = R.drawable.ic_programming)
        "базы данных" -> painterResource(id = R.drawable.ic_databases)
        "алгоритмы" -> painterResource(id = R.drawable.ic_algorithms)
        "ос и сети" -> painterResource(id = R.drawable.ic_os_i_seti)
        "этика" -> painterResource(id = R.drawable.ic_ethics)
        "философия" -> painterResource(id = R.drawable.ic_philosophy)
        "экономика" -> painterResource(id = R.drawable.ic_economy)
        "история" -> painterResource(id = R.drawable.ic_history)
        "география" -> painterResource(id = R.drawable.ic_geography)
        "литература" -> painterResource(id = R.drawable.ic_literature)
        "русский язык" -> painterResource(id = R.drawable.ic_russian_language)
        "физическая культура" -> painterResource(id = R.drawable.ic_physical_education)
        "проектирование по" -> painterResource(id = R.drawable.ic_design_by)
        "цифровая грамотность" -> painterResource(id = R.drawable.ic_digital_literacy)
        else -> painterResource(id = R.drawable.ic_subject)
    }
}

@Composable
fun getBuildingIcon(building: String): androidx.compose.ui.graphics.painter.Painter {
    return when (building) {
        "Главный корпус" -> painterResource(id = R.drawable.ic_main_corpus)
        "Учебный корпус №2" -> painterResource(id = R.drawable.ic_educational_corpus_2)
        "Лабораторный корпус" -> painterResource(id = R.drawable.ic_laboratory_building)
        "Спортивный корпус" -> painterResource(id = R.drawable.ic_sports_corpus)
        "Библиотечный центр" -> painterResource(id = R.drawable.ic_library_center)
        "Институт ИТ" -> painterResource(id = R.drawable.ic_institute_it)
        "Физический корпус" -> painterResource(id = R.drawable.ic_physical_case)
        "Корпус инженерии" -> painterResource(id = R.drawable.ic_engineering_corps)
        "Корпус Экономики" -> painterResource(id = R.drawable.ic_corpus_of_economy)
        "Корпус Психологии" -> painterResource(id = R.drawable.ic_corpus_of_psychology)
        else -> painterResource(id = R.drawable.ic_main_corpus)
    }
}