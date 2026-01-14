package com.example.collegeschedule_pr_23101_fi.data.dto

import androidx.compose.runtime.Immutable

@Immutable
data class ScheduleByDateDto(
    val lessonDate: String,
    val weekday: String,
    val lessons: List<LessonDto>
)