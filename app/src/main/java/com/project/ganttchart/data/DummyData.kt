
package com.project.ganttchart.data

/**
 * These classes represent the kind of response we might receive from an API.
 *
 * Notice that timestamps are Strings, not LocalDateTime.
 * The API sends date/time values as ISO-8601 strings.
 */
data class ResourceApiModel(
    val employeeId: Int,
    val name: String,
    val shiftLabel: String,
    val colorHex: String,
    val tasks: List<TaskApiModel>,
    val idlePeriods: List<IdlePeriodApiModel>
)

data class TaskApiModel(
    val id: Int,
    val name: String,
    val startTime: String,
    val endTime: String,
    val colorHex: String,
    val isFlightTask: Boolean = false
)

data class IdlePeriodApiModel(
    val startTime: String,
    val endTime: String,
    val durationMinutes: Long
)

/**
 * Dummy API response for our Gantt chart.
 *
 * All timestamps follow:
 * YYYY-MM-DDTHH:mm:ss
 *
 * Some tasks intentionally overlap. We want to preserve those overlaps
 * rather than accidentally treating them as idle time.
 */
object DummyGanttData {

    val resources = listOf(

        // Resource 1
        ResourceApiModel(
            employeeId = 101,
            name = "Rahul Sharma",
            shiftLabel = "Morning Shift | 06:00 - 14:00",
            colorHex = "#4A90E2",
            tasks = listOf(
                TaskApiModel(
                    id = 1,
                    name = "Flight AI-202",
                    startTime = "2026-12-24T08:30:00",
                    endTime = "2026-12-24T09:30:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 2,
                    name = "Baggage Handling",
                    startTime = "2026-12-24T09:00:00",
                    endTime = "2026-12-24T10:00:00",
                    colorHex = "#B9E4C9"
                ),
                TaskApiModel(
                    id = 3,
                    name = "Aircraft Inspection",
                    startTime = "2026-12-24T10:30:00",
                    endTime = "2026-12-24T11:15:00",
                    colorHex = "#FFE0A3"
                ),
                TaskApiModel(
                    id = 4,
                    name = "Flight AI-408",
                    startTime = "2026-12-24T12:00:00",
                    endTime = "2026-12-24T13:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                )
            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T10:00:00",
                    endTime = "2026-12-24T10:30:00",
                    durationMinutes = 30
                ),
                IdlePeriodApiModel(
                    startTime = "2026-12-24T11:15:00",
                    endTime = "2026-12-24T12:00:00",
                    durationMinutes = 45
                )
            )
        ),

        // Resource 2
        ResourceApiModel(
            employeeId = 102,
            name = "Priya Reddy",
            shiftLabel = "Morning Shift | 07:00 - 15:00",
            colorHex = "#9B72CF",
            tasks = listOf(
                TaskApiModel(
                    id = 5,
                    name = "Flight AI-315",
                    startTime = "2026-12-24T08:00:00",
                    endTime = "2026-12-24T09:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 6,
                    name = "Passenger Assistance",
                    startTime = "2026-12-24T09:15:00",
                    endTime = "2026-12-24T10:30:00",
                    colorHex = "#F7C6D0"
                ),
                TaskApiModel(
                    id = 7,
                    name = "Gate Preparation",
                    startTime = "2026-12-24T10:00:00",
                    endTime = "2026-12-24T11:00:00",
                    colorHex = "#FFE0A3"
                ),
                TaskApiModel(
                    id = 8,
                    name = "Flight AI-512",
                    startTime = "2026-12-24T12:30:00",
                    endTime = "2026-12-24T13:30:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                )
            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T09:00:00",
                    endTime = "2026-12-24T09:15:00",
                    durationMinutes = 15
                ),
                IdlePeriodApiModel(
                    startTime = "2026-12-24T11:00:00",
                    endTime = "2026-12-24T12:30:00",
                    durationMinutes = 90
                )
            )
        ),

        // Resource 3
        ResourceApiModel(
            employeeId = 103,
            name = "Arjun Kumar",
            shiftLabel = "Afternoon Shift | 12:00 - 20:00",
            colorHex = "#E59A45",
            tasks = listOf(
                TaskApiModel(
                    id = 9,
                    name = "Equipment Check",
                    startTime = "2026-12-24T09:30:00",
                    endTime = "2026-12-24T10:15:00",
                    colorHex = "#FFE0A3"
                ),
                TaskApiModel(
                    id = 10,
                    name = "Flight AI-620",
                    startTime = "2026-12-24T10:00:00",
                    endTime = "2026-12-24T11:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 11,
                    name = "Cargo Loading",
                    startTime = "2026-12-24T11:30:00",
                    endTime = "2026-12-24T12:30:00",
                    colorHex = "#B9E4C9"
                ),
                TaskApiModel(
                    id = 12,
                    name = "Flight AI-730",
                    startTime = "2026-12-24T14:00:00",
                    endTime = "2026-12-24T15:15:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                )
            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T11:00:00",
                    endTime = "2026-12-24T11:30:00",
                    durationMinutes = 30
                ),
                IdlePeriodApiModel(
                    startTime = "2026-12-24T12:30:00",
                    endTime = "2026-12-24T14:00:00",
                    durationMinutes = 90
                )
            )
        ),

        // Resource 4
        ResourceApiModel(
            employeeId = 104,
            name = "Sneha Rao",
            shiftLabel = "Evening Shift | 14:00 - 22:00",
            colorHex = "#D66B8B",
            tasks = listOf(
                TaskApiModel(
                    id = 13,
                    name = "Passenger Boarding",
                    startTime = "2026-12-24T10:30:00",
                    endTime = "2026-12-24T11:30:00",
                    colorHex = "#F7C6D0"
                ),
                TaskApiModel(
                    id = 14,
                    name = "Flight AI-815",
                    startTime = "2026-12-24T11:00:00",
                    endTime = "2026-12-24T12:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 15,
                    name = "Cabin Cleaning",
                    startTime = "2026-12-24T12:30:00",
                    endTime = "2026-12-24T13:30:00",
                    colorHex = "#C9B8F0"
                ),
                TaskApiModel(
                    id = 16,
                    name = "Flight AI-920",
                    startTime = "2026-12-24T15:00:00",
                    endTime = "2026-12-24T16:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                )
            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T12:00:00",
                    endTime = "2026-12-24T12:30:00",
                    durationMinutes = 30
                ),
                IdlePeriodApiModel(
                    startTime = "2026-12-24T13:30:00",
                    endTime = "2026-12-24T15:00:00",
                    durationMinutes = 90
                )
            )
        ),

        // Resource 5
        ResourceApiModel(
            employeeId = 105,
            name = "Kiran Reddy",
            shiftLabel = "Night Shift | 20:00 - 04:00",
            colorHex = "#5C9E8A",
            tasks = listOf(
                TaskApiModel(
                    id = 17,
                    name = "Flight AI-101",
                    startTime = "2026-12-24T13:00:00",
                    endTime = "2026-12-24T14:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 18,
                    name = "Ground Support",
                    startTime = "2026-12-24T14:30:00",
                    endTime = "2026-12-24T15:30:00",
                    colorHex = "#B9E4C9"
                ),
                TaskApiModel(
                    id = 19,
                    name = "Equipment Transfer",
                    startTime = "2026-12-24T15:00:00",
                    endTime = "2026-12-24T16:00:00",
                    colorHex = "#FFE0A3"
                ),
                TaskApiModel(
                    id = 20,
                    name = "Flight AI-205",
                    startTime = "2026-12-24T17:00:00",
                    endTime = "2026-12-24T18:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                )
            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T14:00:00",
                    endTime = "2026-12-24T14:30:00",
                    durationMinutes = 30
                ),
                IdlePeriodApiModel(
                    startTime = "2026-12-24T16:00:00",
                    endTime = "2026-12-24T17:00:00",
                    durationMinutes = 60
                )
            )
        ),


       ResourceApiModel(
                employeeId = 107,
        name = "KK",
        shiftLabel = "Night Shift | 20:00 - 03:00",
        colorHex = "#5C9E8A",
        tasks = listOf(
            TaskApiModel(
                id = 17,
                name = "Flight AI-101",
                startTime = "2026-12-24T17:00:00",
                endTime = "2026-12-24T18:00:00",
                colorHex = "#A8D8FF",
                isFlightTask = true
            ),
            TaskApiModel(
                id = 18,
                name = "Ground Support",
                startTime = "2026-12-24T18:30:00",
                endTime = "2026-12-24T19:30:00",
                colorHex = "#B9E4C9"
            )

        ),
        idlePeriods = listOf(
            IdlePeriodApiModel(
                startTime = "2026-12-24T19:40:00",
                endTime = "2026-12-24T22:30:00",
                durationMinutes = 30
            ),
        )
    ),
        ResourceApiModel(
            employeeId = 108,
            name = "KKR",
            shiftLabel = "Night Shift | 20:00 - 03:00",
            colorHex = "#5C9E8A",
            tasks = listOf(
                TaskApiModel(
                    id = 17,
                    name = "Flight AI-101",
                    startTime = "2026-12-24T17:00:00",
                    endTime = "2026-12-24T18:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 18,
                    name = "Ground Support",
                    startTime = "2026-12-24T18:30:00",
                    endTime = "2026-12-24T19:30:00",
                    colorHex = "#B9E4C9"
                )

            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T19:40:00",
                    endTime = "2026-12-24T22:30:00",
                    durationMinutes = 30
                ),
            )
        ),
        ResourceApiModel(
            employeeId = 109,
            name = "KK",
            shiftLabel = "Night Shift | 20:00 - 03:00",
            colorHex = "#5C9E8A",
            tasks = listOf(
                TaskApiModel(
                    id = 17,
                    name = "Flight AI-101",
                    startTime = "2026-12-24T17:00:00",
                    endTime = "2026-12-24T18:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 18,
                    name = "Ground Support",
                    startTime = "2026-12-24T18:30:00",
                    endTime = "2026-12-24T19:30:00",
                    colorHex = "#B9E4C9"
                )

            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T19:40:00",
                    endTime = "2026-12-24T22:30:00",
                    durationMinutes = 30
                ),
            )
        ),
        ResourceApiModel(
            employeeId = 110,
            name = "KK",
            shiftLabel = "Night Shift | 20:00 - 03:00",
            colorHex = "#5C9E8A",
            tasks = listOf(
                TaskApiModel(
                    id = 17,
                    name = "Flight AI-101",
                    startTime = "2026-12-24T17:00:00",
                    endTime = "2026-12-24T18:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 18,
                    name = "Ground Support",
                    startTime = "2026-12-24T18:30:00",
                    endTime = "2026-12-24T19:30:00",
                    colorHex = "#B9E4C9"
                )

            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T19:40:00",
                    endTime = "2026-12-24T22:30:00",
                    durationMinutes = 30
                ),
            )
        ),
        ResourceApiModel(
            employeeId = 111,
            name = "KK",
            shiftLabel = "Night Shift | 20:00 - 03:00",
            colorHex = "#5C9E8A",
            tasks = listOf(
                TaskApiModel(
                    id = 17,
                    name = "Flight AI-101",
                    startTime = "2026-12-24T17:00:00",
                    endTime = "2026-12-24T18:00:00",
                    colorHex = "#A8D8FF",
                    isFlightTask = true
                ),
                TaskApiModel(
                    id = 18,
                    name = "Ground Support",
                    startTime = "2026-12-24T18:30:00",
                    endTime = "2026-12-24T19:30:00",
                    colorHex = "#B9E4C9"
                )

            ),
            idlePeriods = listOf(
                IdlePeriodApiModel(
                    startTime = "2026-12-24T19:40:00",
                    endTime = "2026-12-24T22:30:00",
                    durationMinutes = 30
                ),
            )
        )







    )
}
