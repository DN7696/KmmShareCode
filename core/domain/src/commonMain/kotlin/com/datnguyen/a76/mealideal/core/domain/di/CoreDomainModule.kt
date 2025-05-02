package com.datnguyen.a76.mealideal.core.domain.di

import com.datnguyen.a76.mealideal.core.domain.usecase.DeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetCurrentUserUseCaseUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IDeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.ISaveCurrentLocationToCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.SaveCurrentLocationToCacheUseCase
import org.koin.dsl.module

val provideCoreDomainModule = module {
    factory<IGetAiKeyUseCase> { GetAiKeyUseCase(get(), get()) }
    factory<IDeleteAiKeyUseCase> { DeleteAiKeyUseCase(get()) }
    factory<ISaveCurrentLocationToCacheUseCase> { SaveCurrentLocationToCacheUseCase(get()) }
    factory<IGetCurrentLocationFromCacheUseCase> { GetCurrentLocationFromCacheUseCase(get()) }
    factory<IGetCurrentUserUseCase> {
        GetCurrentUserUseCaseUseCase(get())
    }
}