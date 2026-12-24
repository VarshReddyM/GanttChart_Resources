package com.project.ganttchart.gantt

import com.project.ganttchart.data.ResourceApiModel
import com.project.ganttchart.model.GanttBlock
import com.project.ganttchart.model.GanttResourceRow
import com.project.ganttchart.model.IdlePeriod
import com.project.ganttchart.model.Resource
import com.project.ganttchart.model.Task
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.collections.map

// Converts raw employee/task data into a chart-friendly row.
fun Resource.toGanttResourceRow(): GanttResourceRow {

    val formatter = DateTimeFormatter.ofPattern("HH:mm")

    // Convert actual tasks into visual blocks.
    val taskBlocks = tasks.map { task ->

        GanttBlock(
            label = task.name,
            subLabel = "${task.startTime.format(formatter)} - " +
                    task.endTime.format(formatter),
            startTime = task.startTime,
            endTime = task.endTime,
            isIdle = false,
            isFlightTask = task.isFlightTask,
            colorHex = task.colorHex
        )
    }

    // Convert received idle periods into visual blocks.
    val idleBlocks = idlePeriods.map { idle ->

        GanttBlock(
            label = "Idle",
            subLabel = "${idle.startTime.format(formatter)} - " +
                    "${idle.endTime.format(formatter)} " +
                    "(${idle.durationMinutes}m)",
            startTime = idle.startTime,
            endTime = idle.endTime,
            isIdle = true,
            isFlightTask = false,
            colorHex = "#E8E8E8"
        )
    }

    // Combine both types of blocks and sort by start time.
    // Overlapping blocks are preserved.
    val allBlocks = (taskBlocks + idleBlocks)
        .sortedBy { it.startTime }

    return GanttResourceRow(
        employeeId = employeeId,
        resourceName = name,
        shiftLabel = shiftLabel,
        blocks = allBlocks,
    )
}

fun ResourceApiModel.toResource(): Resource {

    return Resource(
        employeeId = employeeId,
        name = name,
        shiftLabel = shiftLabel,
        tasks = tasks.map { task ->
            Task(
                id = task.id,
                name = task.name,
                startTime = LocalDateTime.parse(task.startTime),
                endTime = LocalDateTime.parse(task.endTime),
                colorHex = task.colorHex,
                isFlightTask = task.isFlightTask
            )
        },

        idlePeriods = idlePeriods.map { idle ->
            IdlePeriod(
                startTime = LocalDateTime.parse(idle.startTime),
                endTime = LocalDateTime.parse(idle.endTime),
                durationMinutes = idle.durationMinutes
            )
        }
    )
}

fun List<ResourceApiModel>.toGanttRows(): List<GanttResourceRow> {
    return map { apiResource ->
        apiResource.toResource().toGanttResourceRow()
    }
}