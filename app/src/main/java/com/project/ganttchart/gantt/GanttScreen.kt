package com.project.ganttchart.gantt

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.ganttchart.data.DummyGanttData
import com.project.ganttchart.model.GanttBlock
import java.time.format.DateTimeFormatter


private val ResourceColumnWidth = 150.dp
private val ResourceRowHeight = 85.dp

@Composable
fun GanttScreen() {

    // Both the time ruler and every chart row use this same scroll state.
    // This keeps the ruler and task positions horizontally synchronised.
    val horizontalScrollState = rememberScrollState()

    // For now, our dummy API response supplies the resource information.
    val resources = DummyGanttData.resources.toGanttRows()

    val timeScale = remember {
        GanttTimeScale()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Text(
            text = "Supervisor Manpower Gantt Chart",
            fontSize = 20.sp,
            modifier = Modifier.padding(16.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            stickyHeader {
                Row(
                    modifier = Modifier.fillMaxWidth().background(Color.White)
                ) {
                    Box(
                        modifier = Modifier
                            .width(ResourceColumnWidth)
                            .height(55.dp)
                            .border(1.dp, Color.LightGray)
                            .padding(12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text("Resources", fontSize = 14.sp)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(horizontalScrollState)
                    ) {
                        TimeRuler(timeScale = timeScale)
                    }

                }
            }

            items(
                items = resources,
                key = { it.employeeId }
            ) { resource ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(ResourceRowHeight)
                ) {

                    // Fixed resource information column.
                    Column(
                        modifier = Modifier
                            .width(ResourceColumnWidth)
                            .fillMaxHeight()
                            .background(Color.White)
                            .border(1.dp, Color.LightGray)
                            .padding(10.dp),
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = resource.resourceName,
                            fontSize = 14.sp,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = resource.shiftLabel,
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }

                    // Timeline area for this resource.
                    // It uses the exact same horizontal scroll state as the ruler.
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .horizontalScroll(horizontalScrollState)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(timeScale.totalWidth.dp)
                                .fillMaxHeight()
                                .background(Color.White)
                                .border(1.dp, Color.LightGray)
                        ){

                            resource.blocks.forEach {block->
                                GanttBlockItem(
                                    block = block,
                                    timeScale = timeScale
                                )
                            }


                            CurrentTimeIndicator(timeScale)
                        }


                    }
                }

            }
        }
    }
}


@Composable
private fun TimeRuler(
    timeScale: GanttTimeScale
){
    val markers = remember(timeScale.windowStart, timeScale.windowEnd) {
        generateTimeMarkers(
            timeScale.windowStart,
            timeScale.windowEnd
        )
    }

    Box(
        modifier = Modifier.width(timeScale.totalWidth.dp)
            .height(55.dp)
            .background(Color(0xFFF7F7F7))
    ) {
        markers.forEach { marker ->

            val x = timeScale.xFor(marker).dp

            // Every marker is either a full-hour or half-hour marker.
            val isMajor = marker.minute == 0

            // Vertical tick at the marker's timeline position.
            Box(
                modifier = Modifier
                    .offset(x = x)
                    .width(1.dp)
                    .height(
                        when {
                            isMajor -> 22.dp
                            else -> 12.dp
                        }
                    )
                    .background(Color.Gray)
            )

            // Display the time only for major markers (:00 and :30).
           Text(
               text =  marker.format(DateTimeFormatter.ofPattern("HH:mm")),
            fontSize = 11.sp,
            color = Color.DarkGray,
            modifier = Modifier.offset(
                x = x + 4.dp,
                y = 25.dp
            )
           )
        }

//        CurrentTimeIndicator(timeScale = timeScale)
    }
}


@Composable
private fun CurrentTimeIndicator(
    timeScale: GanttTimeScale,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .offset(x = timeScale.nowX.dp)
            .width(2.dp)
            .fillMaxHeight()
            .background(Color.Red)
    )
}


@Composable
fun GanttBlockItem(
    block: GanttBlock,
    timeScale: GanttTimeScale
) {
    // Find the block's horizontal starting position.
    val x = timeScale.xFor(block.startTime)

    // Calculate its visible width within our timeline.
    val width = timeScale.widthFor(
        block.startTime,
        block.endTime
    )

    // Don't draw blocks that are outside the timeline.
    if (width <= 0f) return

    Box(
        modifier = Modifier
            .offset(x = x.dp)
            .width(width.dp)
            .fillMaxHeight()
            .padding(vertical = 10.dp, horizontal = 2.dp)
            .background(
                color = Color(android.graphics.Color.parseColor(block.colorHex)),
                shape = RoundedCornerShape(5.dp)
            )
            .border(
                width = 1.dp,
                color = Color.DarkGray.copy(alpha = 0.2f),
                shape = RoundedCornerShape(5.dp)
            )
            .padding(horizontal = 5.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Show the task name only when there is enough room.
        if (width >= 65f) {
            Text(
                text = block.label,
                fontSize = 11.sp,
                color = Color.DarkGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
