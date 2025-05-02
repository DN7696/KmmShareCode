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
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics


@Composable
fun EatingHistoryDetailContent(
    data: EatingHistoryMetrics,
    onUpdate: (EatingHistoryMetrics) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Eating Preferences",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Food preferences
        Text(
            text = "Dietary Preferences",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )
    }
}