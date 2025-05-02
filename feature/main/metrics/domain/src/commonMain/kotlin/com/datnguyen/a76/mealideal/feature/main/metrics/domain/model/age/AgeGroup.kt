package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age

import kotlinx.serialization.Serializable

@Serializable
enum class AgeGroup {
    CHILD,        // 5-12
    TEENAGER,     // 13-19
    YOUNG_ADULT,  // 20-35
    ADULT,        // 36-50
    MIDDLE_AGED,  // 51-65
    SENIOR;       // 65+
}