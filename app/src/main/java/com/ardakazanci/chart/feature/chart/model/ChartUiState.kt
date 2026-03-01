package com.ardakazanci.chart.feature.chart.model

data class ChartUiState(
    val points: List<ChartPoint>,
    val yAxisLabels: List<String>,
    val xAxisLabels: Map<Int, String>,
    val highlightedDay: Int
)
