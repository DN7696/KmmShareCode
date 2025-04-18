package com.datnguyen.a76.mealideal.feature.main.home.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.ChatGateway
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetCurrentUserMetricsUseCase

fun interface IGetMealRecommendationUseCase : suspend () -> AppResult<String>

class GetMealRecommendationUseCase(
    private val mealGateway: MealGateway,
    private val collectMetricsUseCase: IGetCurrentUserMetricsUseCase,
) : IGetMealRecommendationUseCase {
    override suspend fun invoke(): AppResult<String> {
        val currentMetrics = collectMetricsUseCase()
        if (currentMetrics is AppResult.Error) return AppResult.Error(currentMetrics.errorEntity)
        return mealGateway.getMealRecommendation((currentMetrics as AppResult.Success).data)
    }
}