package com.datnguyen.a76.mealideal.feature.main.history.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.history.domain.gateway.MealHistoryGateway
import com.datnguyen.a76.mealideal.feature.main.history.domain.model.MealHistory

fun interface IGetMealHistoryUseCase : suspend () -> AppResult<MealHistory>

class GetMealHistoryUseCase(
    private val mealHistoryGateway: MealHistoryGateway,
) : IGetMealHistoryUseCase {
    override suspend fun invoke(): AppResult<MealHistory> {
        return mealHistoryGateway.getMealHistory()
    }
}