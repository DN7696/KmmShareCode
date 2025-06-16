package com.datnguyen.a76.mealideal.feature.main.metrics.datasource.di

import com.datnguyen.a76.mealideal.feature.main.metrics.data.datasource.WeatherDataSource
import com.datnguyen.a76.mealideal.feature.main.metrics.datasource.WeatherDataSourceImpl
import org.koin.dsl.module

val provideMetricsDataSourceModule = module {
    factory<WeatherDataSource> {
        WeatherDataSourceImpl(get(), get())
    }
}