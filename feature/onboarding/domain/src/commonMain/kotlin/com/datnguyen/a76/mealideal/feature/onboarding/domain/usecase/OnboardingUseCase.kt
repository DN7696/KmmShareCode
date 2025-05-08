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
    private val getCurrentLocationFromCacheUseCase: IGetCurrentLocationFromCacheUseCase,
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
            autoFillLocationMetricsIfPossible(
                selectedMetrics,
                currentCountry
            )
        )
    }

    private fun autoFillLocationMetricsIfPossible(
        selectedMetrics: List<MetricData>,
        currentCountry: String
    ): List<MetricData> {
        val res = mutableListOf<MetricData>().apply {
            addAll(selectedMetrics)
        }
        var locationMetrics = selectedMetrics.firstOrNull { it.type == MetricType.Location }
        val locationFromCache = getCurrentLocationFromCacheUseCase()

        if (locationMetrics == null) {
            locationFromCache?.let {
                locationMetrics = LocationMetrics(
                    country = currentCountry,
                    locationName = locationFromCache.name,
                    latitude = locationFromCache.lat ?: 0.0,
                    longitude = locationFromCache.long ?: 0.0,
                )
                res.add(locationMetrics)
            }
        } else {
            val currentMetrics = locationMetrics as LocationMetrics
            locationMetrics = LocationMetrics(
                country = currentCountry,
                locationName = currentMetrics.locationName ?: locationFromCache?.name,
                latitude = currentMetrics.latitude,
                longitude = currentMetrics.longitude,
            )
            res.add(locationMetrics)
        }

        locationMetrics?.let {
            res.add(WeatherMetrics())
        }

        return res
    }
}