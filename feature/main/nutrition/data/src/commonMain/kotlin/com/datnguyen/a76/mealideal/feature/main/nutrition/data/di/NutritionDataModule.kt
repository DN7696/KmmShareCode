package com.datnguyen.a76.mealideal.feature.main.nutrition.data.di

import com.datnguyen.a76.mealideal.feature.main.nutrition.data.repository.NutritionRepository
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.gateway.NutritionGateway
import org.koin.dsl.module

val provideNutritionDataModule = module {
    factory<NutritionGateway> { NutritionRepository(get()) }
}