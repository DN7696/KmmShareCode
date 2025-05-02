package com.datnguyen.a76.mealideal.feature.onboarding.presentation.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

data class MetricDataUiItem(
    val metricData: MetricData,
    val isSelected: Boolean
) {
    fun toggleSelectState(): MetricDataUiItem {
        return this.copy(isSelected = this.isSelected.not())
    }

    fun unselectThisItem(): MetricDataUiItem {
        return this.copy(isSelected = false).apply {
            metricData.clearMetricSetting()
        }
    }
}