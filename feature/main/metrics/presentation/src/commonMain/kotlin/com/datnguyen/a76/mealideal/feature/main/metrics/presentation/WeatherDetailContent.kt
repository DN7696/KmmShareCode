package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics

@Composable
fun WeatherDetailContent(
    data: WeatherMetrics,
    onUpdate: (WeatherMetrics) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Weather Preferences",
            style = AppTheme.Typography.h5,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Temperature preference
        Text(
            text = "Preferred Temperature Range",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )
        // Add temperature range slider here

        Spacer(modifier = Modifier.height(16.dp))

        // Humidity preference
        Text(
            text = "Preferred Humidity Level",
            style = AppTheme.Typography.h1,
            color = AppTheme.Colors.onSurface
        )
        // Add humidity level slider here
    }
}