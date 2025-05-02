package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HealthMetrics(
    var conditions: List<HealthCondition> = emptyList(),
    var customConditions: List<String> = emptyList(),
    @SerialName("HealthType")
    override val type: MetricType = MetricType.Health
) : MetricData() {
    override fun isMetricHasSetting(): Boolean = conditions.isNotEmpty() || customConditions.isNotEmpty()

    override fun clearMetricSetting() {
        conditions = emptyList()
        customConditions = emptyList()
    }
}