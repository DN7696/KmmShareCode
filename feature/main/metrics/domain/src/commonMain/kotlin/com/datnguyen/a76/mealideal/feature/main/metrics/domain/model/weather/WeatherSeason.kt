package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather

import kotlinx.serialization.Serializable

@Serializable
enum class WeatherSeason {
    SPRING,
    SUMMER,
    AUTUMN,
    WINTER,
    RAINY,
    DRY;
}