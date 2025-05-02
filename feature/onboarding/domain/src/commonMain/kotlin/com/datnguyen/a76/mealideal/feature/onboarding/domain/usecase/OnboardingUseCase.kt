package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.ISaveUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

fun interface IOnboardingUseCase : suspend (List<MetricData>) -> AppResult<Unit>

class OnboardingUseCase(
    private val onboardingGateway: OnboardingGateway,
    private val saveUserMetricsUseCase: ISaveUserMetricsUseCase
) : IOnboardingUseCase {
    override suspend fun invoke(selectedMetrics: List<MetricData>): AppResult<Unit> {
        onboardingGateway.updateOnboardingState(
            OnboardingData(
                isCompleted = true,
                selectedMetrics = selectedMetrics,
                lastUpdated = 0L
            )
        )
        return saveUserMetricsUseCase.invoke(selectedMetrics)
    }

}