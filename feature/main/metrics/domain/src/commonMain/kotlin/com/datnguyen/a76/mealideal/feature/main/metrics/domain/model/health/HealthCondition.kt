package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health

import kotlinx.serialization.Serializable

@Serializable
enum class HealthCondition {
    OBESITY,
    HEART_DISEASE,
    HIGH_BLOOD_PRESSURE,
    HYPERLIPIDEMIA,
    DIABETES;
}