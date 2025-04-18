package com.datnguyen.a76.mealideal.feature.onboarding.presentation

import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.OnboardingData

sealed class OnboardingScreenState {
    data object Initial : OnboardingScreenState()
    data object Loading : OnboardingScreenState()
    data class Success (val onboardingData: OnboardingData) : OnboardingScreenState()
    data class Error(val errorEntity: ErrorEntity) : OnboardingScreenState()
}