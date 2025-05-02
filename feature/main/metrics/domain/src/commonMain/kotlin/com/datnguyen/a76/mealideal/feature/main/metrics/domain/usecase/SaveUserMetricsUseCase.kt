package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry.MetricRegistry
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

fun interface ISaveUserMetricsUseCase : suspend (List<MetricData>) -> AppResult<Unit>

class SaveUserMetricsUseCase(
    private val metricRegistry: MetricRegistry
) : ISaveUserMetricsUseCase {
    override suspend fun invoke(selectedMetrics: List<MetricData>): AppResult<Unit> {
        return metricRegistry.saveMetrics(selectedMetrics)
    }

}