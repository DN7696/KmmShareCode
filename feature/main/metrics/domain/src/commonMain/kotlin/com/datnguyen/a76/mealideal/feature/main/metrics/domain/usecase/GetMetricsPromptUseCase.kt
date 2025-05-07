package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsPromptGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

fun interface IGetMetricsPromptUseCase : (List<MetricData>) -> List<String>

class GetMetricsPromptUseCase(
    private val metricsPromptGateway: MetricsPromptGateway
) : IGetMetricsPromptUseCase {
    override fun invoke(metrics: List<MetricData>): List<String> {
        return metricsPromptGateway.getPromptForMetrics(metrics)
    }
}