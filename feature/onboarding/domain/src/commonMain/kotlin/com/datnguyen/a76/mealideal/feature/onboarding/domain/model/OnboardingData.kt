package com.datnguyen.a76.mealideal.feature.onboarding.domain.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.Serializable

@Serializable
data class OnboardingData(
    val isCompleted: Boolean = false,
    val selectedMetrics: List<MetricData> = emptyList(),
    val lastUpdated: Long = 0
)