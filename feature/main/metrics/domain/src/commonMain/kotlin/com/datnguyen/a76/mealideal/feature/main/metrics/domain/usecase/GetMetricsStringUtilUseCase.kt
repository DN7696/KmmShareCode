package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import HobbiesActivity
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsStringUtilGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.TastePreference
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherSeason

fun interface IGetMetricsStringUtilUseCase : (Any?) -> String

class GetMetricsStringUtilUseCase(
    private val metricsStringUtilGateway: MetricsStringUtilGateway
) : IGetMetricsStringUtilUseCase {
    override fun invoke(objectInput: Any?): String {
        return when(objectInput) {
            is WeatherSeason -> metricsStringUtilGateway.weatherSeasonDisplayName(objectInput)
            is MetricData -> metricsStringUtilGateway.metricDataDisplayName(objectInput)
            is AgeGroup -> metricsStringUtilGateway.ageGroupDisplayName(objectInput)
            is GenderType -> metricsStringUtilGateway.genderTypeDisplayName(objectInput)
            is HobbiesActivity -> metricsStringUtilGateway.hobbiesActivityDisplayName(objectInput)
            is WeatherCondition -> metricsStringUtilGateway.weatherConditionDisplayName(objectInput)
            is HealthCondition -> metricsStringUtilGateway.healthConditionDisplayName(objectInput)
            is TastePreference -> metricsStringUtilGateway.tasteDisplayName(objectInput)
            is MealType -> metricsStringUtilGateway.mealTypeDisplayName(objectInput)
            else -> ""
        }
    }
}