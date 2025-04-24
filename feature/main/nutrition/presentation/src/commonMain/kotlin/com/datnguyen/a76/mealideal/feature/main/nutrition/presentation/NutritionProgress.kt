package com.datnguyen.a76.mealideal.feature.main.nutrition.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@Composable
fun NutritionProgress(
    label: String,
    current: Int,
    goal: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = AppTheme.Typography.caption
            )
            Text(
                text = "$current/$goal",
                style = AppTheme.Typography.caption
            )
        }

        Spacer(modifier = Modifier.height(2.dp))

        LinearProgressIndicator(
            progress = (current.toFloat() / goal).coerceIn(0f, 1f),
            modifier = Modifier.fillMaxWidth(),
            color = AppTheme.Colors.primary
        )
    }
}
