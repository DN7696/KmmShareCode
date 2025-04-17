package com.datnguyen.a76.mealideal.core.data.di

import com.datnguyen.a76.mealideal.core.data.db.LocalDatabase
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.data.repository.AiKeyRepository
import com.datnguyen.a76.mealideal.core.data.repository.CurrentUserRepository
import com.datnguyen.a76.mealideal.core.domain.gateway.AiKeyGateway
import com.datnguyen.a76.mealideal.core.domain.gateway.CurrentUserGateway
import org.koin.dsl.module


val provideCoreDataModule = module {
    factory { LocalDatabase(get()) }
    factory<AiKeyGateway> { AiKeyRepository(get(), get()) }
    factory<CurrentUserGateway> { CurrentUserRepository(get()) }
}
