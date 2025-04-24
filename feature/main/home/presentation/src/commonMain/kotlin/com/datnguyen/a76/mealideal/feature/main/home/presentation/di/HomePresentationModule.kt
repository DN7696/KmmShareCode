package com.datnguyen.a76.mealideal.feature.main.home.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators.HomeTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators.HomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.chat.ChatViewModel
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideHomeFeaturePresentationModule = module {
    single<IHomeTabScreen> { HomeTabScreen() }

    viewModel { ChatViewModel(get()) }
    viewModel { HomeViewModel(get()) }


    single<IHomeTabNavigatorFactory> { HomeTabNavigatorFactory() }
} 