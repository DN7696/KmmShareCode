package com.datnguyen.a76.mealideal.feature.auth.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IListNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.DetailNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.DetailScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.ListNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.ListScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.MyViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideAuthFeaturePresentationModule = module {
    viewModel { MyViewModel(get(), get()) }
    viewModel { CreateViewModel() }

    single<IListScreen> { ListScreen() }
    single<IDetailScreen> { DetailScreen() }
    single<ICreateScreen> { CreateScreen() }

    single<IListNavigatorFactory> { ListNavigatorFactory() }
    single<IDetailNavigatorFactory> { DetailNavigatorFactory() }
    single<ICreateNavigatorFactory> { CreateNavigatorFactory() }
}