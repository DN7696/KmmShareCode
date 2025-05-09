package com.datnguyen.a76.mealideal.feature.main.meal.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToSuccessData
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.IGetNutritionUseCase
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.ISaveNutritionUseCase
import io.ktor.client.HttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class MealRepository(
    private val httpClient: HttpClient,
    private val database: AppDatabase,
    private val getNutritionUseCase: IGetNutritionUseCase,
    private val saveNutritionUseCase: ISaveNutritionUseCase) : MealGateway {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getMealById(id: String): Meal? = withContext(Dispatchers.IO) {
        database.mealsQueries.getMealWithNutrition(id)
            .executeAsOneOrNull()
            ?.let { row ->
                val nutrition = if (row.caloriesGoal != null) {
                    Nutrition(
                        caloriesGoal = row.caloriesGoal?.toInt(),
                        caloriesConsumed = row.caloriesConsumed?.toInt(),
                        proteinGoal = row.proteinGoal?.toInt(),
                        proteinConsumed = row.proteinConsumed?.toInt(),
                        carbsGoal = row.carbsGoal?.toInt(),
                        carbsConsumed = row.carbsConsumed?.toInt(),
                        fatGoal = row.fatGoal?.toInt(),
                        fatConsumed = row.fatConsumed?.toInt()
                    )
                } else null

                val keywords = try {
                    row.keywordsJson?.let { json.decodeFromString<List<String>>(it) } ?: emptyList()
                } catch (e: Exception) {
                    emptyList()
                }

                Meal(
                    id = row.id,
                    name = row.name,
                    imageUrl = row.imageUrl,
                    type = row.type?.let { MealType.valueOf(it) },
                    description = row.description,
                    matchReason = row.matchReason,
                    nutrition = nutrition,
                    keywords = keywords
                )
            }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun saveMeal(meal: Meal): String = withContext(Dispatchers.IO) {
        // Save nutrition first if exists
        val nutritionId = meal.nutrition?.let { saveNutritionUseCase(it).mapResultToSuccessData() }

        // Create or use meal id
        val mealId = meal.id ?: Uuid.random().toString()

        // Encode keywords to JSON
        val keywordsJson = json.encodeToString(ListSerializer(String.serializer()), meal.keywords)

        // Save meal
        database.mealsQueries.insertMeal(
            id = mealId,
            name = meal.name,
            imageUrl = meal.imageUrl,
            type = meal.type?.name,
            description = meal.description,
            matchReason = meal.matchReason,
            nutritionId = nutritionId,
            keywordsJson = keywordsJson,
            createdAt = Clock.System.now().toEpochMilliseconds()
        )

        return@withContext mealId
    }

    override suspend fun searchMealsByKeyword(keyword: String): List<Meal> = withContext(Dispatchers.IO) {
        database.mealsQueries.getMealsWithKeyword(keyword)
            .executeAsList()
            .map { row ->
                val nutrition = row.nutritionId?.let { getNutritionUseCase(it).mapResultToSuccessData() }

                val keywords = try {
                    row.keywordsJson?.let { json.decodeFromString<List<String>>(it) } ?: emptyList()
                } catch (e: Exception) {
                    emptyList()
                }

                Meal(
                    id = row.id,
                    name = row.name,
                    imageUrl = row.imageUrl,
                    type = row.type?.let { MealType.valueOf(it) },
                    description = row.description,
                    matchReason = row.matchReason,
                    nutrition = nutrition,
                    keywords = keywords
                )
            }
    }
}