package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AgeMetrics(
    var ageGroup: AgeGroup? = null,
    @SerialName("AgeType")
    override val type: MetricType = MetricType.Age
) : MetricData() {
    override fun isMetricHasSetting(): Boolean {
        return ageGroup != null
    }

    override fun clearMetricSetting() {
        ageGroup = null
    }
}