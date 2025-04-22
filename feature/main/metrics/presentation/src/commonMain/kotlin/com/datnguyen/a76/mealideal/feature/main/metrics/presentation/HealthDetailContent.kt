package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Checkbox
import androidx.compose.material.CheckboxColors
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun HealthDetailContent(
    data: MetricData.Health,
    onUpdate: (MetricData.Health) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Health Conditions",
            style = AppTheme.Typography.h3,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        HealthCondition.entries.forEach { condition ->
            if (condition != HealthCondition.NONE) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickableWithRipple {
                            val newConditions = if (data.conditions.contains(condition)) {
                                data.conditions - condition
                            } else {
                                data.conditions + condition
                            }
                            onUpdate(data.copy(conditions = newConditions))
                        }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = data.conditions.contains(condition),
                        onCheckedChange = { checked ->
                            val newConditions = if (checked) {
                                data.conditions + condition
                            } else {
                                data.conditions - condition
                            }
                            onUpdate(data.copy(conditions = newConditions))
                        },
                        colors = checkboxColors

                    )
                    Text(
                        text = condition.displayName,
                        modifier = Modifier.padding(start = 8.dp),
                        color = AppTheme.Colors.onSurface
                    )
                }
            }
        }
    }
}