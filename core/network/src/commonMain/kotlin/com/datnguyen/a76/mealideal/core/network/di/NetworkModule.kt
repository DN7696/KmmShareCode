package com.datnguyen.a76.mealideal.core.network.di

import com.datnguyen.a76.mealideal.core.network.HttpClientProvider
import org.koin.dsl.module

val provideHttpClientModule = module {
    factory {
        HttpClientProvider(get(), get()).httpClient
    }
}
