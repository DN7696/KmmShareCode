package com.datnguyen.a76.mealideal.feature.main.metrics.data.di

import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByAgeMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByGenderMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByHealthMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByHobbiesMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByMealHistoryMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByWeatherMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import org.koin.core.qualifier.named
import org.koin.dsl.module

val provideMetricsDataModule = module {
    factory<MetricSourceGateway>(qualifier = named("age")) {
        ByAgeMetricsRepository()
    }
    factory<MetricSourceGateway>(qualifier = named("gender")) {
        ByGenderMetricsRepository()
    }
    factory<MetricSourceGateway>(qualifier = named("health")) {
        ByHealthMetricsRepository()
    }
    factory<MetricSourceGateway>(qualifier = named("hobbies")) {
        ByHobbiesMetricsRepository()
    }
    factory<MetricSourceGateway>(qualifier = named("weather")) {
        ByWeatherMetricsRepository()
    }
    factory<MetricSourceGateway>(qualifier = named("meal_history")) {
        ByMealHistoryMetricsRepository()
    }
}