package com.datnguyen.a76.mealideal.feature.main.metrics.domain.utils

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType

object MetricsHashUtil {

    /**
     * Tạo hash từ danh sách MetricData
     */
    fun calculateMetricsHash(metrics: List<MetricData>): String {
        // Tạo chuỗi đặc trưng từ các metric
        val hashBuilder = StringBuilder()

        metrics.forEach { metric ->
            hashBuilder.append(metric.type.name)
            hashBuilder.append(":")
            hashBuilder.append(metric.hashCode())
            hashBuilder.append(";")
        }

        return simpleHash(hashBuilder.toString())
    }

    /**
     * Hàm hash đơn giản hoạt động trên tất cả các nền tảng
     */
    private fun simpleHash(input: String): String {
        // Một thuật toán hash đơn giản dựa trên FNV-1a
        var hash = 0x811c9dc5L

        for (char in input) {
            hash = hash xor char.code.toLong()
            hash = hash * 0x01000193L
            hash = hash and 0xffffffffL  // Giữ 32 bit cuối
        }

        // Chuyển đổi thành chuỗi hex
        return hash.toString(16)
    }

    /**
     * Phiên bản fuzzy hash (cho phép nhóm các metrics tương tự)
     */
    fun calculateFuzzyMetricsHash(metrics: List<MetricData>): String {
        val essentialMetrics = metrics.filter { metric ->
            when (metric.type) {
                MetricType.Age, MetricType.Gender, MetricType.EatingHistory -> true
                MetricType.Health -> true
                MetricType.Location -> true
                else -> false
            }
        }

        return calculateMetricsHash(essentialMetrics)
    }
}