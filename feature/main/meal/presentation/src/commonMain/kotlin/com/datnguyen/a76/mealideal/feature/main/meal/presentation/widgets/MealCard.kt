package com.datnguyen.a76.mealideal.feature.main.meal.presentation.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appRemoteAsyncImage
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SecondaryButton
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.nutrition.presentation.NutritionItem

@Composable
fun MealCard(
    meal: Meal,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp),
        elevation = 4.dp,
        shape = RoundedCornerShape(16.dp),
        backgroundColor = AppTheme.Colors.surface
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Meal Image (40% of card height)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.4f)
            ) {
                appRemoteAsyncImage(
                    meal.imageUrl ?: "",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Tag for meal type (lunch, dinner, breakfast)
                Surface(
                    color = AppTheme.Colors.primary.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(bottomEnd = 16.dp),
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Text(
                        text = meal.type?.displayName ?: "",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = AppTheme.Colors.onPrimary,
                        style = AppTheme.Typography.caption
                    )
                }
            }

            // Meal Info (60% of card height)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = meal.name ?: "",
                    style = AppTheme.Typography.h3,
                    color = AppTheme.Colors.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Nutritional info
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    NutritionItem(
                        value = "${meal.nutrition?.caloriesConsumed} kcal",
                        label = "Calo",
                        icon = Icons.Default.Refresh
                    )
                    NutritionItem(
                        value = "${meal.nutrition?.proteinConsumed}g",
                        label = "Protein",
                        icon = Icons.Default.Refresh
                    )
                    NutritionItem(
                        value = "${meal.nutrition?.carbsConsumed}g",
                        label = "Carb",
                        icon = Icons.Default.AccountBox
                    )
                    NutritionItem(
                        value = "${meal.nutrition?.fatConsumed}g",
                        label = "Chất béo",
                        icon = Icons.Default.AccountBox
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Short description
                Text(
                    text = meal.description ?: "",
                    style = AppTheme.Typography.body2,
                    color = AppTheme.Colors.onSurface.copy(alpha = 0.7f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Matching reason
                Text(
                    text = "Phù hợp với bạn vì: ${meal.matchReason}",
                    style = AppTheme.Typography.caption,
                    color = AppTheme.Colors.primary
                )

                Spacer(modifier = Modifier.weight(1f))

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SecondaryButton(
                        text = "Xem công thức",
                        onClick = { /* Show full recipe */ }
                    )

                    PrimaryButton(
                        text = "Đã ăn hôm nay",
                        onClick = { /* Add to history */ }
                    )
                }
            }
        }
    }
}