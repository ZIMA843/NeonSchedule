package com.example.neonschedule.data

data class DayOverride(
    val date: String,
    val lessons: List<Lesson>
)