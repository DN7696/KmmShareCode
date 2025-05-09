package com.datnguyen.a76.mealideal.feature.main.meal.domain.model

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition

import kotlinx.serialization.Serializable

@Serializable
data class Meal(
    val id: String? = null,
    val imageUrl: String? = null,
    val type: MealType? = null,
    val name: String? = null,
    val description: String? = null,
    val calories: Int? = null,
    val protein: Int? = null,
    val carbs: Int? = null,
    val fat: Int? = null,
    val matchReason: String? = null,
    val nutrition: Nutrition? = null,
    val keywords: List<String> = emptyList(),
    // Thông tin nhà hàng (null nếu không có)
    val restaurantName: String? = null,
    val restaurantAddress: String? = null,
    val restaurantDistance: Double? = null, // khoảng cách tính bằng km
    val restaurantRating: Float? = null // điểm đánh giá
)