package com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

interface MetricsPromptGateway {
    fun getPromptForMetrics(metrics: List<MetricData>): List<String>
}