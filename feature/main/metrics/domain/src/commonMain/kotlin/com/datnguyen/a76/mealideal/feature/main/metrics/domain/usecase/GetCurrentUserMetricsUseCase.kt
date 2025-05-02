package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry.MetricRegistry
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType


fun interface IGetCurrentUserMetricsUseCase : suspend () ->  AppResult<List<MetricData>>

class GetCurrentUserMetricsUseCase(
    private val metricRegistry: MetricRegistry
) : IGetCurrentUserMetricsUseCase {
    override suspend fun invoke(): AppResult<List<MetricData>> {
        val results = metricRegistry.collectAll()

        val errors = results.firstOrNull { it is AppResult.Error } as? AppResult.Error
        if (errors != null) {
            return AppResult.Error(errors.errorEntity)
        }

        return AppResult.Success(results.map { result ->
            (result as AppResult.Success).data
        })
    }
}