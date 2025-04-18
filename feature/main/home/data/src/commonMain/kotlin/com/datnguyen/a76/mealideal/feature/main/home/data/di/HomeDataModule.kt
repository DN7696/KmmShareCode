package com.datnguyen.a76.mealideal.feature.main.home.data.di

import com.datnguyen.a76.mealideal.feature.main.home.data.repository.ChatRepository
import com.datnguyen.a76.mealideal.feature.main.home.data.repository.MealRepository
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.ChatGateway
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.MealGateway
import org.koin.dsl.module

val provideHomeFeatureDataModule = module {
    factory<ChatGateway> {
        ChatRepository(get())
    }
    factory<MealGateway> {
        MealRepository(get())
    }
}