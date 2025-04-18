package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class MetricType {
    Age,
    Gender,
    Health,
    Location,
    Weather,
    EatingHistory,
    Hobbies;

    companion object {
        fun getDefaultInitMetricsType() = setOf(
            Age, Gender, Health, Location, Weather, EatingHistory, Hobbies
        )
    }
}
