package com.datnguyen.a76.mealideal.core.navigation

import kotlinx.serialization.Serializable

sealed class ScreenRouter {

    @Serializable
    object SplashRoute: ScreenRouter()

    // Auth
    @Serializable
    object AuthFlowEntryRoute: ScreenRouter()
    @Serializable
    object LoginRoute: ScreenRouter()
    @Serializable
    object RegisterRoute: ScreenRouter()

    // Onboarding
    @Serializable
    object OnboardingFlowEntryRoute: ScreenRouter()
    @Serializable
    object SelectCountryRoute: ScreenRouter()
    @Serializable
    object IntroductionRoute: ScreenRouter()
    @Serializable
    object PermissionRoute: ScreenRouter()
    @Serializable
    data class OnboardingRoute(val countryName: String): ScreenRouter()


    @Serializable
    object HomeWrapperFlowEntryRoute: ScreenRouter()

    // Tab Home
    @Serializable
    object HomeTabFlowEntryRoute: ScreenRouter()
    @Serializable
    object HomeScreenRoute: ScreenRouter()
    @Serializable
    object HomeDetailRoute: ScreenRouter()

    // Tab setting
    @Serializable
    object SettingTabFlowEntryRoute: ScreenRouter()
    @Serializable
    object SettingTabRoute: ScreenRouter()

    @Serializable
    object DemoRootScreenRoute: ScreenRouter()
}