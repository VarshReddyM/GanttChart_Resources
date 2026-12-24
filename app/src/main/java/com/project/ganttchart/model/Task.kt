package com.project.ganttchart.model

import java.time.LocalDateTime

data class Task (
    val id: Int,

    // Human-readable task name.
    val name: String,

    // When the task begins.
    val startTime: LocalDateTime,

    // When the task finishes.
    val endTime: LocalDateTime,

    // Colour of this particular task on the chart.
    val colorHex: String,

    // Helps us distinguish flight tasks from common tasks.
    val isFlightTask: Boolean = false
)