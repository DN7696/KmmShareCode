package com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway

class MetricRegistryFactory(
    private val registry: MetricRegistry,
    private val metrics: List<MetricSourceGateway>
) {
    fun initialize() {
        metrics.forEach { metric ->
            registry.register(metric)
        }
    }
}