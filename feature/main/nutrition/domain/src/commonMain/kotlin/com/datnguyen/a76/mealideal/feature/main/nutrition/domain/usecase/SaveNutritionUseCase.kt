package com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.gateway.NutritionGateway
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition

fun interface ISaveNutritionUseCase : suspend (Nutrition) -> AppResult<String>

class SaveNutritionUseCase(
    private val nutritionGateway: NutritionGateway
) : ISaveNutritionUseCase {
    override suspend fun invoke(nutrition: Nutrition): AppResult<String> {
        return nutritionGateway.saveNutrition(nutrition)
    }
}