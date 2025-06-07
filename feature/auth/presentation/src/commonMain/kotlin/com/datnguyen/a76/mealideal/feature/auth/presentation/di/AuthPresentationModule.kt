package com.datnguyen.a76.mealideal.feature.auth.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationAuthStateFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.MyViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.NavigationAuthStateFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login.LoginScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.screens.register.RegisterScreen
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideAuthFeaturePresentationModule = module {
    viewModel { MyViewModel(get(), get()) }
    viewModel { AuthViewModel(
        signInWithEmailUseCase = get(),
        signUpWithEmailUseCase = get(),
        sendPasswordResetUseCase = get(),
        getCurrentUserUseCase = get(),
        singInWithGoogleUseCase = get(),
        authStateFactory = get()
    ) }

    // KEEP SINGLE for notify from Auth Flow and ob from RootStack
    single<INavigationAuthStateFactory> {
        NavigationAuthStateFactory(get())
    }


    single<ILoginScreen> { LoginScreen() }
    single<IRegisterScreen> { RegisterScreen() }
}