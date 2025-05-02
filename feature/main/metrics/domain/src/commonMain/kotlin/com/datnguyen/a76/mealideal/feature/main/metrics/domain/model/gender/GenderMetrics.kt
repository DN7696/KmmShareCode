package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GenderMetrics(
    var genderType: GenderType? = null,
    @SerialName("GenderType")
    override val type: MetricType = MetricType.Gender
) : MetricData() {
    override fun isMetricHasSetting(): Boolean = genderType != null

    override fun clearMetricSetting() {
        genderType = null
    }
}