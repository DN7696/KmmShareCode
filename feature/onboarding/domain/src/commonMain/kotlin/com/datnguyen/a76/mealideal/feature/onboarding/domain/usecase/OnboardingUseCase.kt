package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.ISaveUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

fun interface IOnboardingUseCase : suspend (List<MetricData>, String) -> AppResult<Unit>

class OnboardingUseCase(
    private val onboardingGateway: OnboardingGateway,
    private val saveUserMetricsUseCase: ISaveUserMetricsUseCase,
) : IOnboardingUseCase {
    override suspend fun invoke(
        selectedMetrics: List<MetricData>,
        currentCountry: String
    ): AppResult<Unit> {
        onboardingGateway.updateOnboardingState(
            OnboardingData(
                isCompleted = true
            )
        )
        return saveUserMetricsUseCase.invoke(
            autoFillLocationAndWeatherMetrics(
                selectedMetrics,
                currentCountry
            )
        )
    }

    private fun autoFillLocationAndWeatherMetrics(
        selectedMetrics: List<MetricData>,
        currentCountry: String
    ): List<MetricData> {
        val res = mutableListOf<MetricData>().apply {
            addAll(selectedMetrics)
        }
        val locationMetrics = selectedMetrics.firstOrNull { it.type == MetricType.Location }
        if (locationMetrics == null) {
            res.add(LocationMetrics(country = currentCountry))
        } else {
            val currentMetrics = locationMetrics as LocationMetrics
            res.add(currentMetrics.copy(country = currentCountry))
        }
        res.add(WeatherMetrics())
        return res
    }
}