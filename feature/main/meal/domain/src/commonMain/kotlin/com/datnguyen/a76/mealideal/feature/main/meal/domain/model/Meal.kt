package com.datnguyen.a76.mealideal.feature.main.meal.domain.model

data class Meal(
    val imageUrl: String? = null,
    val type: MealType? = null,
    val name: String? = null,
    val description: String? = null,
    val calories: Int? = null,
    val protein: Int? = null,
    val carbs: Int? = null,
    val fat: Int? = null,
    val matchReason: String? = null
)