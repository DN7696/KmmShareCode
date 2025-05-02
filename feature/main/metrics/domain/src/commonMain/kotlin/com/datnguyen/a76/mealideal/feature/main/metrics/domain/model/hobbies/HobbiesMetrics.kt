package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies

import HobbiesActivity
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HobbiesMetrics(
    var activities: List<HobbiesActivity> = emptyList(),
    var customActivities: List<String> = emptyList(),
    @SerialName("HobbiesType")
    override val type: MetricType = MetricType.Hobbies
) : MetricData() {
    override fun isMetricHasSetting(): Boolean = activities.isNotEmpty() || customActivities.isNotEmpty()

    override fun clearMetricSetting() {
        activities = emptyList()
        customActivities = emptyList()
    }
}