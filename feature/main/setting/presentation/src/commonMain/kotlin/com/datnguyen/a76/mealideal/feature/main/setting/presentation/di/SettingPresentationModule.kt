package com.datnguyen.a76.mealideal.feature.main.setting.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.core.presentation.di.viewModelHandler
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.navigators.SettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens.SettingTabScreen
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens.SettingViewModel
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.state.SettingSuccessDataState
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideSettingFeaturePresentationModule = module {
    viewModelHandler<SettingSuccessDataState>()
    viewModel {
        SettingViewModel(
            get(),
            getAppSettingUseCase = get(),
            updateAppSettingUseCase = get(),
            signOutUseCase = get(),
            navigationAuthStateFactory = get()
        )
    }

    single<ISettingTabScreen> { SettingTabScreen() }
    single<ISettingTabNavigatorFactory> { SettingTabNavigatorFactory() }
}