package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Checkbox
import androidx.compose.material.RadioButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.radioButtonColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun AgeDetailContent(
    data: MetricData.Age,
    onUpdate: (MetricData.Age) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Select your age group",
            style = AppTheme.Typography.subtitle1,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        AgeGroup.entries.forEach { group ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickableWithRipple { onUpdate(data.copy(ageGroup = group)) }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = data.ageGroup == group,
                    onClick = { onUpdate(data.copy(ageGroup = group)) },
                    colors = radioButtonColors
                )
                Text(
                    text = group.displayName,
                    modifier = Modifier.padding(start = 8.dp),
                    color = AppTheme.Colors.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = data.isExactAge,
                onCheckedChange = { checked ->
                    onUpdate(data.copy(isExactAge = checked))
                },
                colors = checkboxColors
            )
            Text(
                text = "I want to provide my exact age",
                modifier = Modifier.padding(start = 8.dp),
                color = AppTheme.Colors.onSurface
            )
        }
    }
}