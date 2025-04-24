package com.datnguyen.a76.mealideal.feature.main.home.data.di

import com.datnguyen.a76.mealideal.feature.main.home.data.repository.ChatRepository
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.ChatGateway
import org.koin.dsl.module

val provideHomeFeatureDataModule = module {
    factory<ChatGateway> {
        ChatRepository(get())
    }
}