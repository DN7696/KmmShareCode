package com.datnguyen.a76.mealideal.feature.onboarding.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class OnboardingData(
    val isCompleted: Boolean = false,
)