package com.project.ganttchart.model

import java.time.Duration
import java.time.LocalDateTime

// Represents one segment on the Gantt timeline.
// A block can represent either an assigned task or idle time.
data class GanttBlock (
    val label: String,

    val subLabel: String,

    val startTime: LocalDateTime,

    val endTime: LocalDateTime,

    // true means this block represents an idle period.
    val isIdle: Boolean,

    // Helps distinguish flight tasks from other tasks.
    val isFlightTask: Boolean,

    // Hex colour used when drawing the block.
    val colorHex: String

){

    val durationMinutes: Long
        get() = Duration.between(startTime, endTime).toMinutes()
}