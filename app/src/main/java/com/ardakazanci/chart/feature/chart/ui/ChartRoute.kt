package com.ardakazanci.chart.feature.chart.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.ardakazanci.chart.feature.chart.model.ChartPoint
import com.ardakazanci.chart.feature.chart.model.ChartUiState
import com.ardakazanci.chart.ui.theme.ChartTheme

@Composable
fun ChartRoute() {
    val state = remember {
        ChartUiState(
            points = listOf(
                ChartPoint(1, 7_400f),
                ChartPoint(2, 9_500f),
                ChartPoint(3, 10_600f),
                ChartPoint(4, 8_700f),
                ChartPoint(5, 2_400f),
                ChartPoint(6, 3_600f),
                ChartPoint(7, 5_900f),
                ChartPoint(8, 5_100f),
                ChartPoint(9, 4_300f),
                ChartPoint(10, 6_900f),
                ChartPoint(11, 10_200f),
                ChartPoint(12, 6_200f),
                ChartPoint(13, 2_100f),
                ChartPoint(14, 7_200f),
                ChartPoint(15, 6_400f),
                ChartPoint(16, 16_500f),
                ChartPoint(17, 17_900f),
                ChartPoint(18, 13_800f),
                ChartPoint(19, 11_100f),
                ChartPoint(20, 12_000f),
                ChartPoint(21, 5_100f),
                ChartPoint(22, 4_800f),
                ChartPoint(23, 2_300f),
                ChartPoint(24, 4_000f),
                ChartPoint(25, 4_900f),
                ChartPoint(26, 6_300f),
                ChartPoint(27, 7_500f),
                ChartPoint(28, 9_000f),
                ChartPoint(29, 6_700f)
            ),
            yAxisLabels = listOf("20 000", "9750", "500"),
            xAxisLabels = mapOf(1 to "1 Dec", 8 to "8", 15 to "15", 22 to "22", 31 to "31"),
            highlightedDay = 28
        )
    }
    var selectedDay by rememberSaveable { mutableIntStateOf(state.highlightedDay) }

    ChartScreen(
        state = state,
        selectedDay = selectedDay,
        onSelectedDayChange = { selectedDay = it }
    )
}

@Preview(showBackground = true, widthDp = 420, heightDp = 240)
@Composable
private fun ChartRoutePreview() {
    ChartTheme {
        ChartRoute()
    }
}
