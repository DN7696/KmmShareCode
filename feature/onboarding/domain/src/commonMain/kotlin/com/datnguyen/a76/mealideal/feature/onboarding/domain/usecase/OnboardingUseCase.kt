package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.ISaveUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

fun interface IOnboardingUseCase : suspend (List<MetricData>) -> AppResult<Unit>

class OnboardingUseCase(
    private val onboardingGateway: OnboardingGateway,
    private val saveUserMetricsUseCase: ISaveUserMetricsUseCase,
    private val getCurrentLocationFromCacheUseCase: IGetCurrentLocationFromCacheUseCase,
) : IOnboardingUseCase {
    override suspend fun invoke(selectedMetrics: List<MetricData>): AppResult<Unit> {
        onboardingGateway.updateOnboardingState(
            OnboardingData(
                isCompleted = true,
                selectedMetrics = selectedMetrics,
                lastUpdated = 0L
            )
        )
        return saveUserMetricsUseCase.invoke(autoFillLocationMetricsIfPossible(selectedMetrics))
    }

    private fun autoFillLocationMetricsIfPossible(selectedMetrics: List<MetricData>): List<MetricData> {
        val res = mutableListOf<MetricData>().apply {
            addAll(selectedMetrics)
        }
        val locationMetrics = selectedMetrics.firstOrNull { it.type == MetricType.Location }

        if (locationMetrics == null) {
            val locationFromCache = getCurrentLocationFromCacheUseCase()
            locationFromCache?.let {
                res.add(LocationMetrics(
                    locationName = locationFromCache.name,
                    latitude = locationFromCache.lat ?: 0.0,
                    longitude = locationFromCache.long ?: 0.0,
                ))
            }
        }

        return res
    }
}