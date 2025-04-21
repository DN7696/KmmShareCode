package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.ICheckOnboardedUseCase

class NavigationOnboardingStateFactory(
    private val checkOnboardedUseCase: ICheckOnboardedUseCase
) : INavigationOnboardingStateFactory {

    private var isOnboarded: Boolean
    private val observers = mutableListOf<(Boolean) -> Unit>()

    init {
        val checkRes = checkOnboardedUseCase()
        isOnboarded = checkRes is AppResult.Success && checkRes.data == true
    }

    override fun isOnboarded(): Boolean = isOnboarded

    override fun setOnboarded(isOnboarded: Boolean) {
        this.isOnboarded = isOnboarded
        observers.forEach { it(isOnboarded) }
    }

    override fun observeOnboardingState(onChange: (Boolean) -> Unit) {
        observers.add(onChange)
        onChange(isOnboarded)
    }
}