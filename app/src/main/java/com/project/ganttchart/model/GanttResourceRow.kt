package com.project.ganttchart.model

import java.time.LocalDateTime

data class GanttResourceRow (
    val employeeId: Int,
    val resourceName: String,
    val shiftLabel: String,
    val blocks: List<GanttBlock>,
)