package com.datnguyen.a76.mealideal.core.data.di

import com.datnguyen.a76.mealideal.core.data.repository.AiKeyRepository
import com.datnguyen.a76.mealideal.core.data.repository.CurrentUserRepository
import com.datnguyen.a76.mealideal.core.data.repository.LocationRepository
import com.datnguyen.a76.mealideal.core.data.repository.PermissionRepository
import com.datnguyen.a76.mealideal.core.domain.gateway.AiKeyGateway
import com.datnguyen.a76.mealideal.core.domain.gateway.CurrentUserGateway
import com.datnguyen.a76.mealideal.core.domain.gateway.LocationGateway
import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway
import kotlinx.serialization.json.Json
import org.koin.dsl.module


val provideCoreDataModule = module {
    factory<AiKeyGateway> { AiKeyRepository(get(), get()) }
    factory<CurrentUserGateway> { CurrentUserRepository(get()) }
    factory<LocationGateway> { LocationRepository(get(), get()) }
    factory<PermissionGateway> { PermissionRepository(get()) }
    factory {
        Json { ignoreUnknownKeys = true }
    }
}
