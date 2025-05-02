package com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

interface MetricSourceGateway {
    val type: MetricType
    suspend fun collect(): AppResult<MetricData>
    suspend fun updateMetrics(newData: MetricData): AppResult<Unit>
}