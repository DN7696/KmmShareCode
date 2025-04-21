package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
class ByMealHistoryMetricsRepository: MetricSourceGateway {
    override val type: MetricType = MetricType.EatingHistory

    override suspend fun collect(): AppResult<MetricData> {
        return AppResult.Success(MetricData.Age())
    }

    override suspend fun updateMetrics(newData: MetricData) {
    }
}