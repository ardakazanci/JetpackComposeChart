package com.ardakazanci.chart.feature.chart.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ardakazanci.chart.feature.chart.model.ChartUiState
import com.ardakazanci.chart.feature.chart.ui.components.LineChartCard
import com.ardakazanci.chart.ui.theme.ChartBackgroundBottom
import com.ardakazanci.chart.ui.theme.ChartBackgroundTop
import com.ardakazanci.chart.ui.theme.ChartTheme

@Composable
fun ChartScreen(
    state: ChartUiState,
    selectedDay: Int,
    onSelectedDayChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(ChartBackgroundTop, ChartBackgroundBottom)
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        LineChartCard(
            state = state,
            selectedDay = selectedDay,
            onSelectedDayChange = onSelectedDayChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        )
    }
}

@Preview(showBackground = true, widthDp = 420, heightDp = 240)
@Composable
private fun ChartScreenPreview() {
    ChartTheme {
        ChartRoute()
    }
}
