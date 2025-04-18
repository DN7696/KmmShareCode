package com.datnguyen.a76.mealideal.feature.main.setting.domain.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.Serializable

@Serializable
data class MetricSettings(
    val selectedMetrics: Set<MetricType>,
    val metricPreferences: Map<MetricType, MetricData>
)