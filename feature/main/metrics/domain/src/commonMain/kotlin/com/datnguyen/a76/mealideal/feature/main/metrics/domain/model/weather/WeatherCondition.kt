package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather

import kotlinx.serialization.Serializable

@Serializable
enum class WeatherCondition {
    SUNNY,
    PARTLY_CLOUDY,
    CLOUDY,
    RAINY,
    STORMY,
    SNOWY,
    FOGGY,
    WINDY;
}