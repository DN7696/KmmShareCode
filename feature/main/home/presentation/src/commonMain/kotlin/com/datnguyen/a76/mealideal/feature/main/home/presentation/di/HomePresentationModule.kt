package com.datnguyen.a76.mealideal.feature.main.home.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.presentation.di.viewModelHandler
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.HomeTabDetailScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.HomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.chat.ChatViewModel
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home.HomeScreenSuccessDataState
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideHomeFeaturePresentationModule = module {
    viewModelHandler<HomeScreenSuccessDataState>()

    viewModel { ChatViewModel(get()) }
    viewModel { HomeViewModel(get(), get()) }

    single<IHomeTabScreen> { HomeTabScreen() }
    single<IHomeTabDetailScreen> { HomeTabDetailScreen() }
}