package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.serialization.Serializable

@Serializable
sealed class MetricData {
    @Serializable
    data class AgeData(val value: Int) : MetricData()

    @Serializable
    data class GenderData(val value: String) : MetricData()

    @Serializable
    data class LocationData(
        val country: String,
        val region: String,
        val coordinates: Long? = null
    ) : MetricData()

    // ... các loại data khác
}