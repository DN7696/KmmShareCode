package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

fun interface IGetInitialMetricsUseCase : suspend () -> AppResult<List<MetricData>>

class GetInitialMetricsUseCase(
) : IGetInitialMetricsUseCase {
    override suspend fun invoke(): AppResult<List<MetricData>> {
        return AppResult.Success(MetricData.getDefaultInitMetricsData())
    }
}