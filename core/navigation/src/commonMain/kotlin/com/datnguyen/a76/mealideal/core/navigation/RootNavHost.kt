package com.datnguyen.a76.mealideal.core.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.datnguyen.a76.mealideal.core.navigation.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.auth.authGraph
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.IHomeWrapperScreen
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.homeWrapperNavHost
import com.datnguyen.a76.mealideal.core.navigation.onboarding.onboardingGraph
import com.datnguyen.a76.mealideal.core.navigation.splash.splashGraph
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun appNavHost() {

    val rootNavController = rememberNavController()

    NavHost(
        navController = rootNavController,
        startDestination = ScreenRouter.SplashRoute
    ) {
        composable<ScreenRouter.DemoRootScreenRoute> {
            // Test screen in root
        }

        splashGraph(rootNavController)

        // Nested graph: Auth
        // Note: Nested graph != other_nav_host
        // Still can you rootNavController to navigate in this nested
        // Chi khi nao khac host - nhu tab homeWrapepr thi moi dung nav khac nhau
        // Con chung 1 host - nested graph van dung chung 1 nav
        navigation<ScreenRouter.AuthFlowEntryRoute>(startDestination = ScreenRouter.LoginRoute) {
            authGraph(rootNavController)
        }

        // Nested graph: Onboarding
        navigation<ScreenRouter.OnboardingFlowEntryRoute>(startDestination = ScreenRouter.PermissionRoute) {
            onboardingGraph(rootNavController)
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
                        homeWrapperNavHost(
                            currentTabSelected,
                            rootNavController,
                            tabHomeNavController,
                            tabSettingNavController
                        )
                    }
                )
            }
        }
    }
}