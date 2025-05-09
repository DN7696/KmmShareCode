package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherMetrics(
    val temperature: Float? = null,
    val humidity: Float? = null,
    val weatherSeason: WeatherSeason? = null,
    val weatherCondition: WeatherCondition? = null,
    val mealType: MealType? = null,
    @SerialName("WeatherType")
    override val type: MetricType = MetricType.Weather
) : MetricData() {
    override fun isMetricHasSetting(): Boolean {
        return temperature != null || weatherCondition != null || weatherSeason != null || mealType != null
    }
}

