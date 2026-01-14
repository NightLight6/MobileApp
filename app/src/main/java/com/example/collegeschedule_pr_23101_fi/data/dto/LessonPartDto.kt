package com.example.collegeschedule_pr_23101_fi.data.dto

import androidx.compose.runtime.Immutable

@Immutable
data class LessonPartDto(
    val subject: String,
    val teacher: String,
    val teacherPosition: String,
    val classroom: String,
    val building: String,
    val address: String
)