package com.example.neonschedule.data

data class DaySchedule(
    val dayOfWeek: Int,
    val lessons: List<Lesson>
)