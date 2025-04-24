package com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetCurrentUserMetricsUseCase

fun interface IGetMealRecommendationUseCase : suspend () -> AppResult<Meal>

class GetMealRecommendationUseCase(
    private val mealGateway: MealGateway,
    private val collectMetricsUseCase: IGetCurrentUserMetricsUseCase,
) : IGetMealRecommendationUseCase {
    override suspend fun invoke(): AppResult<Meal> {
        val currentMetrics = collectMetricsUseCase()
        if (currentMetrics is AppResult.Error) return AppResult.Error(currentMetrics.errorEntity)
        return mealGateway.getMealRecommendation((currentMetrics as AppResult.Success).data)
    }
}