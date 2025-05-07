package com.datnguyen.a76.mealideal.feature.main.metrics.domain.di

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry.MetricRegistry
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry.MetricRegistryFactory
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.GetCurrentUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.GetInitialMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.GetMetricsPromptUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.GetMetricsStringUtilUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetCurrentUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetInitialMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsPromptUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsStringUtilUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.ISaveUserMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.SaveUserMetricsUseCase
import org.koin.dsl.module

val provideMetricsDomainModule = module {
    factory<IGetCurrentUserMetricsUseCase> {
        GetCurrentUserMetricsUseCase(get())
    }

    factory<IGetInitialMetricsUseCase> {
        GetInitialMetricsUseCase()
    }

    factory<ISaveUserMetricsUseCase> {
        SaveUserMetricsUseCase(get())
    }

    factory<IGetMetricsPromptUseCase> {
        GetMetricsPromptUseCase(get())
    }

    factory<IGetMetricsStringUtilUseCase> {
        GetMetricsStringUtilUseCase(get())
    }

    // Init registry
    single { MetricRegistry() }
    // Init factory
    single {
        MetricRegistryFactory(
            registry = get(),
            metrics = getAll() // all MetricSourceGateway was provided as abstract gateway -> need qualifier name
        )
    }
    // Call factory execute at startTime
    single(createdAtStart = true) {
        get<MetricRegistryFactory>().initialize()
    }
}