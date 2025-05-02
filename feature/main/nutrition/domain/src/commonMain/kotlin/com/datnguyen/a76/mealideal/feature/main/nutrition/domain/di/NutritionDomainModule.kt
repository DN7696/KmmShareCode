package com.datnguyen.a76.mealideal.feature.main.nutrition.domain.di

import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.GetNutritionUseCase
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.IGetNutritionUseCase
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.ISaveNutritionUseCase
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.usecase.SaveNutritionUseCase
import org.koin.dsl.module

val provideNutritionDomainModule = module {
    factory<ISaveNutritionUseCase> {
        SaveNutritionUseCase(get())
    }
    factory<IGetNutritionUseCase> {
        GetNutritionUseCase(get())
    }
}