package com.datnguyen.a76.mealideal.feature.main.nutrition.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@Composable
fun NutritionItem(
    value: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppTheme.Colors.primary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            style = AppTheme.Typography.body1,
            color = AppTheme.Colors.onSurface
        )

        Text(
            text = label,
            style = AppTheme.Typography.caption,
            color = AppTheme.Colors.onSurface.copy(alpha = 0.7f)
        )
    }
}