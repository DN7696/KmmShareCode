package com.datnguyen.a76.mealideal.feature.main.setting.domain.di

import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.GetAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IGetAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.ISignOutUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IUpdateAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.SignOutUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.UpdateAppSettingUseCase
import org.koin.dsl.module

val provideSettingDomainFeatureModule = module {
    factory<IGetAppSettingUseCase> { GetAppSettingUseCase(get()) }
    factory<IUpdateAppSettingUseCase> { UpdateAppSettingUseCase(get()) }
    factory<ISignOutUseCase> { SignOutUseCase(get(), get()) }
}