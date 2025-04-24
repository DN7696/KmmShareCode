package com.datnguyen.a76.mealideal.feature.main.history.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.history.domain.model.MealHistory
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

interface MealHistoryGateway {
    suspend fun getMealHistory(): AppResult<MealHistory>
}