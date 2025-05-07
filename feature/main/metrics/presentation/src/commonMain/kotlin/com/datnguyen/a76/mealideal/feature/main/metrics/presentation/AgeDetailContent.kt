package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.RadioButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.radioButtonColors
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics

@Composable
fun AgeDetailContent(
    inputData: AgeMetrics = AgeMetrics(),
    onAgeMetricUpdate: (AgeMetrics) -> Unit,
    onGetUiText: (Any) -> String
) {
    Column(
        modifier = Modifier
            .fillMaxSize().padding(horizontal = 16.dp)
    ) {
        Text(
            text = appString(SharedRes.strings.age_metric_des),
            style = AppTheme.Typography.h5,
            color = AppTheme.Colors.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column {
            AgeGroup.entries.forEach { ageGroup ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickableWithRipple { onAgeMetricUpdate(inputData.copy(ageGroup = ageGroup)) }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = inputData.ageGroup == ageGroup,
                        onClick = {
                            onAgeMetricUpdate(inputData.copy(ageGroup = ageGroup))
                        },
                        colors = radioButtonColors
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = onGetUiText(ageGroup),
                        color = AppTheme.Colors.onSurface
                    )
                }
            }
        }
    }
}