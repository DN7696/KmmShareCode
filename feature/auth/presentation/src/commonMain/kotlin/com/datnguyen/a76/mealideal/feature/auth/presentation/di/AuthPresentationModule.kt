package com.datnguyen.a76.mealideal.feature.auth.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.state.IAuthStateFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthStateFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.CreateViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.DetailNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.DetailScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.HomeTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.HomeTabScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.ListNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.ListScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.LoginNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.MyViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.RegisterNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.RegisterScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.SettingTabNavigatorFactory
import com.datnguyen.a76.mealideal.feature.auth.presentation.SettingTabScreen
import com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login.LoginScreen
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideAuthFeaturePresentationModule = module {
    viewModel { MyViewModel(get(), get()) }
    viewModel { AuthViewModel(
        signInWithEmailUseCase = get(),
        signUpWithEmailUseCase = get(),
        signOutUseCase = get(),
        sendPasswordResetUseCase = get(),
        getCurrentUserUseCase = get(),
        singInWithGoogleUseCase = get(),
        authStateFactory = get()
    ) }
    viewModel { CreateViewModel() }

    // KEEP SINGLE for notify from Auth Flow and ob from RootStack
    single<IAuthStateFactory> {
        AuthStateFactory(get())
    }

    single<IListScreen> { ListScreen() }
    single<IDetailScreen> { DetailScreen() }
    single<ICreateScreen> { CreateScreen() }

    single<ILoginScreen> { LoginScreen() }
    single<IRegisterScreen> { RegisterScreen() }
    single<IHomeTabScreen> { HomeTabScreen() }
    single<ISettingTabScreen> { SettingTabScreen() }

    single<IListNavigatorFactory> { ListNavigatorFactory() }
    single<IDetailNavigatorFactory> { DetailNavigatorFactory() }
    single<ICreateNavigatorFactory> { CreateNavigatorFactory() }

    single<ILoginNavigatorFactory> { LoginNavigatorFactory() }
    single<IRegisterNavigatorFactory> { RegisterNavigatorFactory() }
    single<IHomeTabNavigatorFactory> { HomeTabNavigatorFactory() }
    single<ISettingTabNavigatorFactory> { SettingTabNavigatorFactory() }
}