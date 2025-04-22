package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Checkbox
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun LocationDetailContent(
    data: MetricData.Location,
    onUpdate: (MetricData.Location) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Location Settings",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Country selection
        Text(
            text = "Select your country",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )
        // Add country dropdown here

        Spacer(modifier = Modifier.height(16.dp))

        // Location permission
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = data.usePreciseLocation,
                onCheckedChange = { checked ->
                    onUpdate(data.copy(usePreciseLocation = checked))
                },
                colors = checkboxColors
            )
            Text(
                text = "Use precise location for better recommendations",
                modifier = Modifier.padding(start = 8.dp),
                color = AppTheme.Colors.onSurface
            )
        }
    }
}