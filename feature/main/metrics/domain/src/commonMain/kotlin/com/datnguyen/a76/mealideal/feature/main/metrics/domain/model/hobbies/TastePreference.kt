package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies

import kotlinx.serialization.Serializable

@Serializable
enum class TastePreference {
    SWEET,
    SALTY,
    SPICY,
    SOUR,
    BITTER,
    BLAND
}