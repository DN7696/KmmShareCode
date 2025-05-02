package com.datnguyen.a76.mealideal.feature.main.nutrition.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition

interface NutritionGateway {
    suspend fun getNutritionById(id: String): AppResult<Nutrition?>
    suspend fun saveNutrition(nutrition: Nutrition): AppResult<String>
}