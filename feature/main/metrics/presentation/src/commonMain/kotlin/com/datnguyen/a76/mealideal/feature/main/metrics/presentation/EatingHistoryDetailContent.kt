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
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.checkboxColors
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.Allergy
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.FoodPreference
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

@Composable
fun EatingHistoryDetailContent(
    data: MetricData.EatingHistory,
    onUpdate: (MetricData.EatingHistory) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Eating Preferences",
            style = AppTheme.Typography.body2
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Food preferences
        Text(
            text = "Dietary Preferences",
            style = AppTheme.Typography.h3
        )
        FoodPreference.entries.forEach { preference ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val newPreferences = if (data.preferences.contains(preference)) {
                            data.preferences - preference
                        } else {
                            data.preferences + preference
                        }
                        onUpdate(data.copy(preferences = newPreferences))
                    }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = data.preferences.contains(preference),
                    onCheckedChange = { checked ->
                        val newPreferences = if (checked) {
                            data.preferences + preference
                        } else {
                            data.preferences - preference
                        }
                        onUpdate(data.copy(preferences = newPreferences))
                    },
                    colors = checkboxColors
                )
                Text(
                    text = preference.displayName,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Allergies
        Text(
            text = "Allergies",
            style = AppTheme.Typography.h3
        )
        Allergy.entries.forEach { allergy ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val newAllergies = if (data.allergies.contains(allergy)) {
                            data.allergies - allergy
                        } else {
                            data.allergies + allergy
                        }
                        onUpdate(data.copy(allergies = newAllergies))
                    }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = data.allergies.contains(allergy),
                    onCheckedChange = { checked ->
                        val newAllergies = if (checked) {
                            data.allergies + allergy
                        } else {
                            data.allergies - allergy
                        }
                        onUpdate(data.copy(allergies = newAllergies))
                    },
                    colors = checkboxColors
                )
                Text(
                    text = allergy.displayName,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}