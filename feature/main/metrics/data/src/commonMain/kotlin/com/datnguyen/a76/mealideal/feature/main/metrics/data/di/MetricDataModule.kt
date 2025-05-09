package com.datnguyen.a76.mealideal.feature.main.metrics.data.di

import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByAgeMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByGenderMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByHealthMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByHobbiesMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByLocationMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByMealHistoryMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.ByWeatherMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.MetricPromptRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.MetricUtilStringRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsPromptGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsStringUtilGateway
import org.koin.core.qualifier.named
import org.koin.dsl.module

val provideMetricsDataModule = module {
    factory<MetricSourceGateway>(qualifier = named("age")) {
        ByAgeMetricsRepository(get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("gender")) {
        ByGenderMetricsRepository(get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("health")) {
        ByHealthMetricsRepository(get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("hobbies")) {
        ByHobbiesMetricsRepository(get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("weather")) {
        ByWeatherMetricsRepository(get(), get(), get(), get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("meal_history")) {
        ByMealHistoryMetricsRepository(get(), get(), get())
    }
    factory<MetricSourceGateway>(qualifier = named("location")) {
        ByLocationMetricsRepository(get(), get(), get(), get())
    }

    factory<MetricsPromptGateway> {
        MetricPromptRepository(get(), get())
    }

    factory<MetricsStringUtilGateway> {
        MetricUtilStringRepository(get())
    }
}