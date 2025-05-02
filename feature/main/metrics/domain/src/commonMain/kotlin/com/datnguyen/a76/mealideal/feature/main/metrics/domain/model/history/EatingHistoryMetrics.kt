package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EatingHistoryMetrics(
    val historyMealIds: List<Int> = emptyList(),
    @SerialName("EatingHistoryType")
    override val type: MetricType = MetricType.EatingHistory
) : MetricData()