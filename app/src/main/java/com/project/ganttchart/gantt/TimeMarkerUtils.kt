package com.project.ganttchart.gantt

import java.time.LocalDateTime

fun  generateTimeMarkers(
    start: LocalDateTime,
    end: LocalDateTime
): List<LocalDateTime> {
    val markers = mutableListOf<LocalDateTime>()

    // Start at the next whole minute.
    var current = start.withSecond(0).withNano(0)

    if (current.isBefore(start)) {
        current = current.plusMinutes(1)
    }

    while (!current.isAfter(end)) {

        // Only include full-hour and half-hour markers.
        if (current.minute == 0 || current.minute == 30) {
            markers.add(current)
        }

        current = current.plusMinutes(1)
    }

    return markers
}