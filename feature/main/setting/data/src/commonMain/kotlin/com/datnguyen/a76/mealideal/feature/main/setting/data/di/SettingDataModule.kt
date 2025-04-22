package com.datnguyen.a76.mealideal.feature.main.setting.data.di

import com.datnguyen.a76.mealideal.feature.main.setting.data.repository.AppSettingRepository
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SettingGateway
import org.koin.dsl.module

val provideSettingDataFeatureModule = module {
    factory<SettingGateway> { AppSettingRepository(get()) }
}