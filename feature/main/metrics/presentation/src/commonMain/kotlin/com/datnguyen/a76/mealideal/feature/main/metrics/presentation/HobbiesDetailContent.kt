package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Checkbox
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.TastePreference

@Composable
fun HobbiesDetailContent(
    data: HobbiesMetrics,
    onUpdate: (HobbiesMetrics) -> Unit,
    onGetUiText: (Any) -> String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp).padding(horizontal = 16.dp)
    ) {
        Text(
            text = appString(SharedRes.strings.hobbies_history_metric_des),
            style = AppTheme.Typography.h5,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = appString(SharedRes.strings.hobbies_taste),
            style = AppTheme.Typography.subtitle1,
            color = AppTheme.Colors.onSurface
        )

        TastePreference.entries.forEach { taste ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickableWithRipple {
                        val newTaste = if (data.tastePreferences.contains(taste)) {
                            data.tastePreferences - taste
                        } else {
                            data.tastePreferences + taste
                        }
                        onUpdate(data.copy(tastePreferences = newTaste))
                    }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = data.tastePreferences.contains(taste),
                    onCheckedChange = { checked ->
                        val newTaste = if (checked) {
                            data.tastePreferences + taste
                        } else {
                            data.tastePreferences - taste
                        }
                        onUpdate(data.copy(tastePreferences = newTaste))
                    },
                    colors = checkboxColors
                )
                Text(
                    text = onGetUiText(taste),
                    modifier = Modifier.padding(start = 8.dp),
                    color = AppTheme.Colors.onSurface
                )
            }
        }

        Divider(color = AppTheme.Colors.onSurface)
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = appString(SharedRes.strings.hobbies_activity),
            style = AppTheme.Typography.subtitle1,
            color = AppTheme.Colors.onSurface
        )

        HobbiesActivity.entries.forEach { activity ->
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
                    text = onGetUiText(activity),
                    modifier = Modifier.padding(start = 8.dp),
                    color = AppTheme.Colors.onSurface
                )
            }
        }
    }
}