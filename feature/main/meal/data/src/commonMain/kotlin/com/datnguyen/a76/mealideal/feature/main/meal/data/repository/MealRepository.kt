package com.datnguyen.a76.mealideal.feature.main.meal.data.repository

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import io.ktor.client.HttpClient

class MealRepository(private val httpClient: HttpClient) : MealGateway {
    override suspend fun getMealRecommendation(metrics: Map<MetricType, AppResult<MetricData>>): AppResult<Meal> {

        val data = metrics.map {
            (it.value as AppResult.Success).data
        }.fold("", { x, y ->
            "$x - $y"
        })
        return AppResult.Success(Meal())
    }

}
