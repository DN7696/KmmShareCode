package com.datnguyen.a76.mealideal.feature.main.meal.domain.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import kotlinx.datetime.Clock
import kotlinx.serialization.Serializable

@Serializable
data class MealRecommendation(
    val id: String? = null,
    val meal: Meal,
    val metrics: List<MetricData>,
    val score: Float = 1.0f,
    val createdAt: Long = Clock.System.now().toEpochMilliseconds(),
    val expiresAt: Long? = null
)