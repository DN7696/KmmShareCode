package com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

interface OnboardingGateway {
    fun getOnboardingState(): AppResult<OnboardingData>
    suspend fun updateOnboardingState(state: OnboardingData): AppResult<Unit>
    fun isPassedOnboarding(): AppResult<Boolean>
}