package com.datnguyen.a76.mealideal.core.domain.di

import com.datnguyen.a76.mealideal.core.domain.usecase.DeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.DeleteWeatherKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetCurrentUserUseCaseUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.GetPermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.GetPermissionDeniedAlwaysState
import com.datnguyen.a76.mealideal.core.domain.usecase.GetWeatherKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IDeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IDeleteWeatherKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetPermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetPermissionDeniedAlwaysState
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetWeatherKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.ISaveCurrentLocationToCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.ISavePermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.ISavePermissionDeniedAlwaysState
import com.datnguyen.a76.mealideal.core.domain.usecase.SaveCurrentLocationToCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.SavePermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.SavePermissionDeniedAlwaysState
import org.koin.dsl.module

val provideCoreDomainModule = module {
    factory<IGetAiKeyUseCase> { GetAiKeyUseCase(get(), get()) }
    factory<IDeleteAiKeyUseCase> { DeleteAiKeyUseCase(get()) }
    factory<IGetWeatherKeyUseCase> { GetWeatherKeyUseCase(get()) }
    factory<IDeleteWeatherKeyUseCase> { DeleteWeatherKeyUseCase(get()) }
    factory<ISaveCurrentLocationToCacheUseCase> { SaveCurrentLocationToCacheUseCase(get()) }
    factory<IGetCurrentLocationFromCacheUseCase> { GetCurrentLocationFromCacheUseCase(get()) }
    factory<IGetPermissionDeniedAlwaysState> { GetPermissionDeniedAlwaysState(get()) }
    factory<ISavePermissionDeniedAlwaysState> { SavePermissionDeniedAlwaysState(get()) }
    factory<IGetPermissionCancelCount> { GetPermissionCancelCount(get()) }
    factory<ISavePermissionCancelCount> { SavePermissionCancelCount(get()) }
    factory<IGetCurrentUserUseCase> {
        GetCurrentUserUseCaseUseCase(get())
    }
}