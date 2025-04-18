package com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

class MetricRegistry {
    private val metrics = mutableMapOf<MetricType, MetricSourceGateway>()

    fun register(metric: MetricSourceGateway) {
        metrics[metric.type] = metric
    }

    fun unregister(type: MetricType) {
        metrics.remove(type)
    }

    suspend fun collectAll(): Map<MetricType, AppResult<MetricData>> {
        return metrics.mapValues { (_, metric) ->
            metric.collect()
        }
    }

    suspend fun collect(types: Set<MetricType>): Map<MetricType, AppResult<MetricData>> {
        return metrics.filterKeys { it in types }
            .mapValues { (_, metric) ->
                metric.collect()
            }
    }
}