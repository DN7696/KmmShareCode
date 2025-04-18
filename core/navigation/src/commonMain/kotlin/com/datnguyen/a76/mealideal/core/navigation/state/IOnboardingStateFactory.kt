package com.datnguyen.a76.mealideal.core.navigation.state

interface IOnboardingStateFactory {
    fun isOnboarded(): Boolean
    fun setOnboarded(isOnboarded: Boolean)
    fun observeOnboardingState(onChange: (Boolean) -> Unit)
}