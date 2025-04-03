package com.datnguyen.a76.mealideal.feature.auth.presentation.di

import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.presentation.MyViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideAuthFeaturePresentationModule = module {
    viewModel { MyViewModel(get(), get()) }
}