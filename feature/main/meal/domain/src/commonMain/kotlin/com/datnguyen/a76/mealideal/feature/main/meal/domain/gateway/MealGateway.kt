package com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

interface MealGateway {
    suspend fun getMealById(id: String): Meal?
    suspend fun saveMeal(meal: Meal): String
    suspend fun searchMealsByKeyword(keyword: String): List<Meal>
}