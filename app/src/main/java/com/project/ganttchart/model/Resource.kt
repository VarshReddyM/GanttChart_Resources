package com.project.ganttchart.model

import java.time.LocalDateTime

data class Resource(
    val employeeId: Int,
    val name: String,

    // Just a display label, not used in timeline calculations.
    val shiftLabel: String,
    val tasks: List<Task>,
    val idlePeriods: List<IdlePeriod>
)