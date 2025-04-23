package com.datnguyen.a76.mealideal.feature.main.setting.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.navigators.SettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens.SettingTabScreen
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens.SettingViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideSettingFeaturePresentationModule = module {
    viewModel {
        SettingViewModel(
            getAppSettingUseCase = get(),
            updateAppSettingUseCase = get(),
            signOutUseCase = get(),
            navigationAuthStateFactory = get()
        )
    }

    single<ISettingTabScreen> { SettingTabScreen() }
    single<ISettingTabNavigatorFactory> { SettingTabNavigatorFactory() }
}