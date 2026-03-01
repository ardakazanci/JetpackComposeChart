package com.ardakazanci.chart.feature.chart.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ardakazanci.chart.feature.chart.model.ChartPoint
import com.ardakazanci.chart.feature.chart.model.ChartUiState
import com.ardakazanci.chart.ui.theme.ChartAccentEnd
import com.ardakazanci.chart.ui.theme.ChartAccentStart
import com.ardakazanci.chart.ui.theme.ChartAxis
import com.ardakazanci.chart.ui.theme.ChartBackgroundTop
import com.ardakazanci.chart.ui.theme.ChartCardBackground
import com.ardakazanci.chart.ui.theme.ChartCardOverlay
import com.ardakazanci.chart.ui.theme.ChartGrid
import com.ardakazanci.chart.ui.theme.ChartTheme
import kotlin.math.max
import kotlin.math.abs

@Composable
fun LineChartCard(
    state: ChartUiState,
    selectedDay: Int,
    onSelectedDayChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val leftPadding = 58.dp
    val topPadding = 22.dp
    val rightPadding = 18.dp
    val bottomPadding = 30.dp
    val density = LocalDensity.current
    val leftPaddingPx = with(density) { leftPadding.toPx() }
    val rightPaddingPx = with(density) { rightPadding.toPx() }
    val totalDays = remember(state.points) {
        max(31, state.points.maxOfOrNull(ChartPoint::day) ?: 31)
    }
    val selectedPoint = remember(selectedDay, state.points) {
        state.points.minByOrNull { abs(it.day - selectedDay) } ?: state.points.first()
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = 34.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = ChartAccentStart.copy(alpha = 0.24f),
                spotColor = ChartBackgroundTop.copy(alpha = 0.55f)
            )
            .clip(RoundedCornerShape(18.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(ChartCardOverlay, ChartCardBackground)
                ),
                shape = RoundedCornerShape(18.dp)
            )
            .pointerInput(state.points, totalDays) {
                detectDragGestures(
                    onDragStart = { offset ->
                        onSelectedDayChange(
                            dayFromTouchPosition(
                                touchX = offset.x,
                                width = size.width.toFloat(),
                                leftPaddingPx = leftPaddingPx,
                                rightPaddingPx = rightPaddingPx,
                                points = state.points,
                                totalDays = totalDays
                            )
                        )
                    }
                ) { change, _ ->
                    if (change.positionChanged()) {
                        change.consume()
                    }
                    onSelectedDayChange(
                        dayFromTouchPosition(
                            touchX = change.position.x,
                            width = size.width.toFloat(),
                            leftPaddingPx = leftPaddingPx,
                            rightPaddingPx = rightPaddingPx,
                            points = state.points,
                            totalDays = totalDays
                        )
                    )
                }
            }
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = leftPadding,
                    top = topPadding,
                    end = rightPadding,
                    bottom = bottomPadding
                )
        ) {
            val chartWidth = size.width
            val chartHeight = size.height
            val minValue = 500f
            val maxValue = 20_000f
            val majorRows = 8
            val axisY = chartHeight

            for (row in 0..majorRows) {
                val y = chartHeight * row / majorRows
                drawLine(
                    color = ChartGrid,
                    start = Offset(0f, y),
                    end = Offset(chartWidth, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            for (day in 0..totalDays) {
                val x = chartWidth * day / totalDays
                val tickHeight = if (day % 7 == 0 || day == totalDays) 10.dp.toPx() else 5.dp.toPx()
                drawLine(
                    color = ChartAxis.copy(alpha = if (day % 7 == 0 || day == totalDays) 0.55f else 0.3f),
                    start = Offset(x, axisY),
                    end = Offset(x, axisY - tickHeight),
                    strokeWidth = 1.dp.toPx()
                )
            }

            drawLine(
                color = ChartAxis,
                start = Offset(0f, axisY),
                end = Offset(chartWidth, axisY),
                strokeWidth = 1.4.dp.toPx()
            )

            val points = state.points.map { point ->
                Offset(
                    x = ((point.day - 1).toFloat() / (totalDays - 1).toFloat()) * chartWidth,
                    y = chartHeight - ((point.value - minValue) / (maxValue - minValue)) * chartHeight
                )
            }

            val linePath = buildSmoothPath(points)

            drawPath(
                path = linePath,
                brush = Brush.horizontalGradient(
                    colors = listOf(ChartAccentStart, ChartAccentEnd)
                ),
                style = Stroke(
                    width = 5.dp.toPx(),
                    cap = StrokeCap.Round
                )
            )

            val highlightedX = ((selectedPoint.day - 1).toFloat() / (totalDays - 1).toFloat()) * chartWidth
            val highlightedY = chartHeight -
                ((selectedPoint.value - minValue) / (maxValue - minValue)) * chartHeight

            drawLine(
                color = Color.White.copy(alpha = 0.16f),
                start = Offset(highlightedX, highlightedY),
                end = Offset(highlightedX, axisY),
                strokeWidth = 1.dp.toPx()
            )

            drawCircle(
                color = Color.White.copy(alpha = 0.16f),
                radius = 13.dp.toPx(),
                center = Offset(highlightedX, highlightedY)
            )
            drawCircle(
                brush = Brush.horizontalGradient(
                    colors = listOf(ChartAccentStart, ChartAccentEnd)
                ),
                radius = 6.dp.toPx(),
                center = Offset(highlightedX, highlightedY)
            )
            drawCircle(
                color = Color.White,
                radius = 3.dp.toPx(),
                center = Offset(highlightedX, highlightedY)
            )

            val triangleSize = 7.dp.toPx()
            drawPath(
                path = Path().apply {
                    moveTo(highlightedX, axisY - triangleSize * 0.4f)
                    lineTo(highlightedX - triangleSize, axisY + triangleSize * 0.8f)
                    lineTo(highlightedX + triangleSize, axisY + triangleSize * 0.8f)
                    close()
                },
                color = Color.White
            )

            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color.Transparent, ChartCardBackground.copy(alpha = 0.08f))
                ),
                topLeft = Offset.Zero,
                size = Size(chartWidth, chartHeight),
                blendMode = BlendMode.SrcOver
            )
        }

        YAxisLabels(
            labels = state.yAxisLabels,
            topPadding = topPadding,
            bottomPadding = bottomPadding,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 10.dp)
        )

        XAxisLabels(
            labels = state.xAxisLabels,
            leftPadding = leftPadding,
            rightPadding = rightPadding,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 8.dp)
        )
    }
}

@Composable
private fun YAxisLabels(
    labels: List<String>,
    topPadding: Dp,
    bottomPadding: Dp,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = topPadding, bottom = bottomPadding),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.Start
    ) {
        labels.forEach { label ->
            Text(
                text = label,
                color = ChartAxis,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Start
            )
        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
private fun XAxisLabels(
    labels: Map<Int, String>,
    leftPadding: Dp,
    rightPadding: Dp,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(start = leftPadding, end = rightPadding)
    ) {
        val availableWidth = maxWidth
        labels.forEach { (day, label) ->
            val fraction = (day - 1).toFloat() / 30f
            Text(
                text = label,
                color = ChartAxis,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = availableWidth * fraction)
            )
        }
    }
}

private fun buildSmoothPath(points: List<Offset>): Path {
    return Path().apply {
        if (points.isEmpty()) return@apply
        moveTo(points.first().x, points.first().y)
        for (index in 1 until points.size) {
            val previous = points[index - 1]
            val current = points[index]
            val controlX = (previous.x + current.x) / 2f
            cubicTo(
                x1 = controlX,
                y1 = previous.y,
                x2 = controlX,
                y2 = current.y,
                x3 = current.x,
                y3 = current.y
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 420, heightDp = 240)
@Composable
private fun LineChartCardPreview() {
    ChartTheme {
        LineChartCard(
            state = ChartUiState(
                points = listOf(
                    ChartPoint(1, 7_400f),
                    ChartPoint(8, 5_100f),
                    ChartPoint(15, 6_400f),
                    ChartPoint(22, 4_800f),
                    ChartPoint(29, 6_700f)
                ),
                yAxisLabels = listOf("20 000", "9750", "500"),
                xAxisLabels = mapOf(1 to "1 Dec", 8 to "8", 15 to "15", 22 to "22", 31 to "31"),
                highlightedDay = 28
            ),
            selectedDay = 28,
            onSelectedDayChange = {},
            modifier = Modifier.fillMaxSize()
        )
    }
}

private fun dayFromTouchPosition(
    touchX: Float,
    width: Float,
    leftPaddingPx: Float,
    rightPaddingPx: Float,
    points: List<ChartPoint>,
    totalDays: Int
): Int {
    if (points.isEmpty()) return 1
    val chartWidth = (width - leftPaddingPx - rightPaddingPx).coerceAtLeast(1f)
    val normalizedX = (touchX - leftPaddingPx).coerceIn(0f, chartWidth)

    return points.minByOrNull { point ->
        val pointX = ((point.day - 1).toFloat() / (totalDays - 1).toFloat()) * chartWidth
        abs(pointX - normalizedX)
    }?.day ?: points.first().day
}
