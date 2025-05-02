package com.datnguyen.a76.mealideal.feature.main.nutrition.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SecondaryButton
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition

@Composable
fun NutritionCard(
    nutrition: Nutrition,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = 2.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Chỉ số dinh dưỡng hôm nay",
                    style = AppTheme.Typography.subtitle1
                )

                SecondaryButton(
                    text = "Chỉnh sửa",
                    onClick = onEditClick
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Calories progress
            NutritionProgress(
                label = "Calo",
                current = nutrition.caloriesConsumed ?: 0,
                goal = nutrition.caloriesGoal ?: 0
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Protein progress
            NutritionProgress(
                label = "Protein",
                current = nutrition.proteinConsumed ?: 0,
                goal = nutrition.proteinGoal ?: 0
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Carbs progress
            NutritionProgress(
                label = "Carb",
                current = nutrition.carbsConsumed ?: 0,
                goal = nutrition.carbsGoal ?: 0
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Fat progress
            NutritionProgress(
                label = "Chất béo",
                current = nutrition.fatConsumed ?: 0,
                goal = nutrition.fatGoal ?: 0
            )
        }
    }
}
