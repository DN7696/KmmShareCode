package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import kotlinx.serialization.Serializable

@Serializable
abstract class MetricData {
    abstract val type: MetricType
    var updatedAt: Long? = null

    open fun isMetricHasSetting(): Boolean = false
    open fun clearMetricSetting() {}

    companion object {
        fun getDefaultInitMetricsData() = listOf(
            AgeMetrics(),
            GenderMetrics(),
            LocationMetrics(),
            HealthMetrics(),
            HobbiesMetrics()
        )
    }
}