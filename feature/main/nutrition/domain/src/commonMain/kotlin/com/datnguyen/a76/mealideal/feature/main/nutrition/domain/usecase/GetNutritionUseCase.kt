package com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.gateway.NutritionGateway
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition

fun interface IGetNutritionUseCase : suspend (String?) -> AppResult<Nutrition?>

class GetNutritionUseCase(
    private val nutritionGateway: NutritionGateway
) : IGetNutritionUseCase {
    override suspend fun invoke(id: String?): AppResult<Nutrition?> {
        if (id == null) {
            return AppResult.Error(ErrorEntity.DomainSpecificError(DomainErrorType.InvalidInputError))
        }
        return nutritionGateway.getNutritionById(id)
    }
}