package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.RadioButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.radioButtonColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.GenderType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun GenderDetailContent(
    data: MetricData.Gender,
    onUpdate: (MetricData.Gender) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Select your gender",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        GenderType.entries.forEach { gender ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickableWithRipple { onUpdate(data.copy(value = gender)) }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = data.value == gender,
                    onClick = { onUpdate(data.copy(value = gender)) },
                    colors = radioButtonColors
                )
                Text(
                    text = gender.displayName,
                    modifier = Modifier.padding(start = 8.dp),
                    color = AppTheme.Colors.onSurface
                )
            }
        }
    }
}