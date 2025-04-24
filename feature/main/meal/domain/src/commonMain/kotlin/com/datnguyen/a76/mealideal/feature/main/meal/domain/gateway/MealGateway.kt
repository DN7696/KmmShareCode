package com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

interface MealGateway {
    suspend fun getMealRecommendation(metrics: Map<MetricType, AppResult<MetricData>>): AppResult<Meal>
}