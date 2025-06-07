package com.datnguyen.a76.mealideal.core.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.datnguyen.a76.mealideal.core.navigation.auth.authGraph
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.IHomeWrapperScreen
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.homeWrapperNavHost
import com.datnguyen.a76.mealideal.core.navigation.onboarding.onboardingGraph
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationAuthStateFactory
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun appNavHost(
    authStateFactory: INavigationAuthStateFactory,
    onboardingStateFactory: INavigationOnboardingStateFactory,
) {

    val rootNavController = rememberNavController()
    val authFlowNavController = rememberNavController()
    val onboardingFlowNavController = rememberNavController()

    var authState by rememberSaveable { mutableStateOf(authStateFactory.isAuthenticated()) }
    var onBoardingState by rememberSaveable { mutableStateOf(onboardingStateFactory.isOnboarded()) }

    LaunchedEffect(Unit) {
        authStateFactory.observeAuthState { isAuthenticated ->
            authState = isAuthenticated
        }
        onboardingStateFactory.observeOnboardingState { isOnboarded ->
            onBoardingState = isOnboarded
        }
    }

    NavHost(
        navController = rootNavController,
        startDestination = ScreenRouter.HomeWrapperFlowEntryRoute
    ) {
        composable<ScreenRouter.DemoRootScreenRoute> {
            // Test screen in root
        }

        // Nested graph: Auth
        navigation<ScreenRouter.AuthFlowEntryRoute>(startDestination = ScreenRouter.LoginRoute) {
            authGraph(authFlowNavController, rootNavController)
        }

        // Nested graph: Onboarding
        navigation<ScreenRouter.OnboardingFlowEntryRoute>(startDestination = ScreenRouter.SelectCountryRoute) {
            onboardingGraph(onboardingFlowNavController, rootNavController)
        }

        // Nested graph: Home Wrapper
        navigation<ScreenRouter.HomeWrapperFlowEntryRoute>(startDestination = ScreenRouter.HomeTabFlowEntryRoute) {
            composable<ScreenRouter.HomeTabFlowEntryRoute> {
                val homeWrapperWithBottomNavigationScreen: IHomeWrapperScreen = koinInject()
                val tabHomeNavController = rememberNavController()
                val tabSettingNavController = rememberNavController()
                var currentTabSelected by rememberSaveable {
                    mutableIntStateOf(
                        0
                    )
                }

                homeWrapperWithBottomNavigationScreen.getScreen(
                    currentTabIndex = currentTabSelected,
                    onTabIndexChange = {
                        currentTabSelected = it
                    },
                    homeWrapperNavHost = {
                        homeWrapperNavHost(currentTabSelected, rootNavController, tabHomeNavController, tabSettingNavController)
                    }
                )
            }
        }
    }


    if (!authState) {
        rootNavController.navigate(ScreenRouter.AuthFlowEntryRoute)
    } else if (!onBoardingState) {
        rootNavController.navigate(ScreenRouter.OnboardingFlowEntryRoute)
    } else {
        rootNavController.navigate(ScreenRouter.HomeWrapperFlowEntryRoute)
    }
}