package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway

fun interface ICheckOnboardedUseCase : () -> AppResult<Boolean>

class CheckOnboardedUseCase(
    private val onboardingGateway: OnboardingGateway
) : ICheckOnboardedUseCase {
    override fun invoke(): AppResult<Boolean> {
        return onboardingGateway.isPassedOnboarding()
    }
}