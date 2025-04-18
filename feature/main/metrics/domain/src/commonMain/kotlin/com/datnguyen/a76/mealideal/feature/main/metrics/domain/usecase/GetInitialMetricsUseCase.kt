package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

fun interface IGetInitialMetricsUseCase : suspend () -> AppResult<Set<MetricType>>

class GetInitialMetricsUseCase(
) : IGetInitialMetricsUseCase {
    override suspend fun invoke(): AppResult<Set<MetricType>> {
        return AppResult.Success(MetricType.getDefaultInitMetricsType())
    }
}