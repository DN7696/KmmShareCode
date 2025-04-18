package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.serialization.Serializable

@Serializable
sealed class MetricType {
    data object Age : MetricType()
    data object Gender : MetricType()
    data object Health : MetricType()
    data object Location : MetricType()
    data object Weather : MetricType()
    data object FoodPreferences : MetricType()
    data object EatingHistory : MetricType()
    data object Hobbies : MetricType()
    // Có thể thêm các loại metrics khác
}
