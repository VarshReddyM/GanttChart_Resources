package com.project.ganttchart.model

import java.time.LocalDateTime

// Represents an idle period received in our data.
data class IdlePeriod(
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val durationMinutes: Long
)