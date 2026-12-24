package com.project.ganttchart.gantt

import java.time.Duration
import java.time.LocalDateTime

data class GanttTimeScale(
    // Current time when the chart is created.
    val nowTime: LocalDateTime = LocalDateTime.now(),

    // How far back the timeline starts.
    val bufferMinutes: Long = 15,

    // How far ahead the timeline extends.
    val windowMinutes: Long = 12 * 60,

    // Horizontal space occupied by one minute.
    val dpPerMinute: Float = 2f
){
    // Beginning of our visible timeline.
    val windowStart: LocalDateTime =
        nowTime.minusMinutes(bufferMinutes)

    // End of our visible timeline.
    val windowEnd: LocalDateTime =
        nowTime.plusMinutes(windowMinutes)

    val totalWidth: Float =
        (bufferMinutes + windowMinutes) * dpPerMinute

    // Convert a timestamp into an X coordinate.
    // Values outside the visible window are clipped to its edges.
    fun xFor(time: LocalDateTime): Float {

        val minutes = Duration.between(windowStart, time).toMillis() / 60000f

        return (minutes * dpPerMinute).coerceIn(0f, totalWidth)
    }

    // Calculate the visible width of a task or idle block.
    // This clips blocks that extend outside the chart window.
    fun widthFor(
        start: LocalDateTime,
        end: LocalDateTime
    ): Float {

        val visibleStart = maxOf(start, windowStart)
        val visibleEnd = minOf(end, windowEnd)

        if (visibleEnd <= visibleStart) return 0f

        val durationMinutes =
            Duration.between(visibleStart, visibleEnd).toMillis() / 60000f

        return durationMinutes * dpPerMinute
    }

    val nowX: Float = xFor(nowTime)

}