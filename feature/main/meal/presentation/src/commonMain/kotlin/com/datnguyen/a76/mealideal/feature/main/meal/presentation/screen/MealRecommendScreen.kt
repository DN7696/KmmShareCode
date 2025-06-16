package com.datnguyen.a76.mealideal.feature.main.meal.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.ads.AdMobBanner
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.presentation.widgets.MealCard
import com.datnguyen.a76.mealideal.feature.main.nutrition.presentation.NutritionCard

@Composable
fun MealRecommendScreen(
    meal: Meal
) {

    // Content
    Column(
        modifier = Modifier
            .fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Hôm nay bạn nên ăn gì?",
                    style = AppTheme.Typography.h2,
                    color = AppTheme.Colors.onBackground
                )
                Text(
                    text = "Dựa trên thông tin cá nhân của bạn",
                    style = AppTheme.Typography.body2,
                    color = AppTheme.Colors.onBackground.copy(alpha = 0.6f)
                )
            }

            // Refresh button
            IconButton(onClick = {  }) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Làm mới gợi ý",
                    tint = AppTheme.Colors.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        MealCard(
            meal = meal,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        meal.nutrition?.let {
            NutritionCard(
                nutrition = it,
                onEditClick = { /* Navigate to metrics screen */ }
            )
        }

        Box(modifier = Modifier.padding(1.dp)) {
            AdMobBanner()
        }
    }
}