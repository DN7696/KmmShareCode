package com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Nutrition(
    val caloriesGoal: Int? = null,
    val caloriesConsumed: Int? = null,
    val proteinGoal: Int? = null,
    val proteinConsumed: Int? = null,
    val carbsGoal: Int? = null,
    val carbsConsumed: Int? = null,
    val fatGoal: Int? = null,
    val fatConsumed: Int? = null
)
