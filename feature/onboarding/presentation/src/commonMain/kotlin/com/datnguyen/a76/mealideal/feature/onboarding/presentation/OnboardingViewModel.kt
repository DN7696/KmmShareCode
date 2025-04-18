package com.datnguyen.a76.mealideal.feature.onboarding.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.navigation.state.IOnboardingStateFactory
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IOnboardingUseCase
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val onboardingStateFactory: IOnboardingStateFactory,
    private val onboardingUseCase: IOnboardingUseCase
): ViewModel() {

    fun completeOnboarding() {
        viewModelScope.launch {
            onboardingUseCase(MetricType.getDefaultInitMetricsType()).handleResult(
                onSuccess = { _ ->
                    onboardingStateFactory.setOnboarded(true)
                }
            )
        }
    }
}