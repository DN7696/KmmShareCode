package com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry.MetricRegistry
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType


fun interface IGetCurrentUserMetricsUseCase : suspend () ->  AppResult<Map<MetricType, AppResult<MetricData>>>

class GetCurrentUserMetricsUseCase(
    private val metricRegistry: MetricRegistry
) : IGetCurrentUserMetricsUseCase {
    override suspend fun invoke(): AppResult<Map<MetricType, AppResult<MetricData>>> {
        val results = metricRegistry.collectAll()

        // Kiểm tra xem có lỗi nào không
        val errors = results.filterValues { it is AppResult.Error }
        if (errors.isNotEmpty()) {
            throw Exception("Failed to collect some metrics: ${errors.keys}")
        }

        // Lấy dữ liệu thành công
        results.mapValues { (_, result) ->
            (result as AppResult.Success).data
        }

        return AppResult.Success(results)
    }
}