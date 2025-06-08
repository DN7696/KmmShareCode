package com.datnguyen.a76.mealideal.feature.onboarding.presentation.state

import com.datnguyen.a76.mealideal.feature.onboarding.presentation.model.MetricDataUiItem

data class OnboardingSuccessDataState(
    val availableMetrics: List<MetricDataUiItem>,
    val showingDetailMetric: MetricDataUiItem? = null,
    val canProceed: Boolean,
    val isSheetLoading: Boolean = false,
    val isPassOnBoarding: Boolean = false
) {
    fun isThisMetricSelected(metricDataUiItem: MetricDataUiItem): Boolean {
        return availableMetrics.firstOrNull { it == metricDataUiItem }?.isSelected == true
    }

    fun isSelectedAtLeastOneMetric() = availableMetrics.any { it.isSelected }
}