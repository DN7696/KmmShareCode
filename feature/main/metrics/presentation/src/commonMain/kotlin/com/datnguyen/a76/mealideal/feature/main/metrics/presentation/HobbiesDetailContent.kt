package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.clickable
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
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.Activity
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun HobbiesDetailContent(
    data: MetricData.Hobbies,
    onUpdate: (MetricData.Hobbies) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Hobbies and Interests",
            style = AppTheme.Typography.body2,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        Activity.entries.forEach { activity ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickableWithRipple {
                        val newActivities = if (data.activities.contains(activity)) {
                            data.activities - activity
                        } else {
                            data.activities + activity
                        }
                        onUpdate(data.copy(activities = newActivities))
                    }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = data.activities.contains(activity),
                    onCheckedChange = { checked ->
                        val newActivities = if (checked) {
                            data.activities + activity
                        } else {
                            data.activities - activity
                        }
                        onUpdate(data.copy(activities = newActivities))
                    },
                    colors = checkboxColors
                )
                Text(
                    text = activity.displayName,
                    modifier = Modifier.padding(start = 8.dp),
                    color = AppTheme.Colors.onSurface
                )
            }
        }
    }
}