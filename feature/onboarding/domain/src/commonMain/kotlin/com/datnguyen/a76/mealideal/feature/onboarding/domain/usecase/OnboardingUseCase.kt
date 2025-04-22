package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

fun interface IOnboardingUseCase : suspend (List<MetricData>) -> AppResult<String>

class OnboardingUseCase(
    private val onboardingGateway: OnboardingGateway
) : IOnboardingUseCase {
    override suspend fun invoke(selectedMetrics: List<MetricData>): AppResult<String> {
        onboardingGateway.updateOnboardingState(
            OnboardingData(
                isCompleted = true,
                selectedMetrics = selectedMetrics,
                lastUpdated = 0L
            )
        )
//        userPreferencesRepository.updateSelectedMetrics(selectedMetrics)
        return AppResult.Success("123")
    }

}