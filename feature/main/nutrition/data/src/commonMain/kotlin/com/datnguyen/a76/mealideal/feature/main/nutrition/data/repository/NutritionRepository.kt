package com.datnguyen.a76.mealideal.feature.main.nutrition.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.gateway.NutritionGateway
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class NutritionRepository(
    private val database: AppDatabase
) : NutritionGateway {

    override suspend fun getNutritionById(id: String): AppResult<Nutrition?> = withContext(Dispatchers.IO) {
        database.nutritionQueries.getNutritionById(id)
            .executeAsOneOrNull()
            ?.let { entity ->
                AppResult.Success(
                    Nutrition(
                        caloriesGoal = entity.caloriesGoal?.toInt(),
                        caloriesConsumed = entity.caloriesConsumed?.toInt(),
                        proteinGoal = entity.proteinGoal?.toInt(),
                        proteinConsumed = entity.proteinConsumed?.toInt(),
                        carbsGoal = entity.carbsGoal?.toInt(),
                        carbsConsumed = entity.carbsConsumed?.toInt(),
                        fatGoal = entity.fatGoal?.toInt(),
                        fatConsumed = entity.fatConsumed?.toInt()
                    )
                )
            } ?: AppResult.Success(null)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun saveNutrition(nutrition: Nutrition): AppResult<String> = withContext(Dispatchers.IO) {
        val id = Uuid.random().toString()
        database.nutritionQueries.insertNutrition(
            id = id,
            caloriesGoal = nutrition.caloriesGoal?.toLong(),
            caloriesConsumed = nutrition.caloriesConsumed?.toLong(),
            proteinGoal = nutrition.proteinGoal?.toLong(),
            proteinConsumed = nutrition.proteinConsumed?.toLong(),
            carbsGoal = nutrition.carbsGoal?.toLong(),
            carbsConsumed = nutrition.carbsConsumed?.toLong(),
            fatGoal = nutrition.fatGoal?.toLong(),
            fatConsumed = nutrition.fatConsumed?.toLong(),
            createdAt = Clock.System.now().toEpochMilliseconds()
        )
        AppResult.Success(id)
    }
}