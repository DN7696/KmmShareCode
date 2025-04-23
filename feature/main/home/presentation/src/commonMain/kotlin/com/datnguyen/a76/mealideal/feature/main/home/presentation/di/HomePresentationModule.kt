package com.datnguyen.a76.mealideal.feature.main.home.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators.HomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.ChatViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideHomeFeaturePresentationModule = module {
    single<IHomeTabScreen> { HomeTabScreen() }

    viewModel { ChatViewModel(get(), get()) }
} 