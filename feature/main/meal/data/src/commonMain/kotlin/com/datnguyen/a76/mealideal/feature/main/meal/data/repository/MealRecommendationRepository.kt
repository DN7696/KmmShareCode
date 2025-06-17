package com.datnguyen.a76.mealideal.feature.main.meal.data.repository

import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccessSuspend
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationAiDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationFireStoreDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationLocalDbDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealRecommendationGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsPromptUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.utils.MetricsHashUtil.calculateMetricsHash
import dev.icerock.moko.resources.format

class MealRecommendationRepository(
    private val aiDataSource: MealRecommendationAiDataSource,
    private val fireStoreDataSource: MealRecommendationFireStoreDataSource,
    private val localDbDataSource: MealRecommendationLocalDbDataSource,
    private val getMetricsPromptUseCase: IGetMetricsPromptUseCase,
    private val mokoResByNativeCall: MokoResByNativeCall
) : MealRecommendationGateway {

    override suspend fun getMealRecommendation(metrics: List<MetricData>): AppResult<MealRecommendation?> {
        val metricsHash = calculateMetricsHash(metrics)

        localDbDataSource.getMealRecommendation(metricsHash).let { resultFromDb ->
            if (resultFromDb is AppResult.Success && resultFromDb.data != null)
                return resultFromDb
        }

        fireStoreDataSource.getMealRecommendation(metricsHash).let { resultFromFireStore ->
            if (resultFromFireStore is AppResult.Success && resultFromFireStore.data != null) {
                localDbDataSource.saveRecommendation(metricsHash, resultFromFireStore.data!!)
                return resultFromFireStore
            }
        }

        val metricPrompt = getMetricsPromptUseCase(metrics)
        val finalPrompt = getMealRecommendationPrompt(metricPrompt)
        return aiDataSource.getMealRecommendation(finalPrompt).doOnSuccessSuspend {
            it.data?.let { mealRecommendation ->
                localDbDataSource.saveRecommendation(metricsHash, mealRecommendation)
                fireStoreDataSource.saveRecommendation(metricsHash, mealRecommendation)
            }
        }
    }

    private fun getMealRecommendationPrompt(metricPrompts: List<String>): String {
        val userInfo = metricPrompts.joinToString("-")
        return mokoResByNativeCall.getString(
            SharedRes.strings.final_structured_prompt.format(
                userInfo
            )
        )
    }
}
