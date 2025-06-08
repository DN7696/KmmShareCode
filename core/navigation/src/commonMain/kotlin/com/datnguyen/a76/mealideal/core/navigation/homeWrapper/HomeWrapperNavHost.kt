package com.datnguyen.a76.mealideal.core.navigation.homeWrapper

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.homeTabGraph
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabSetting.settingTabGraph

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraphBuilder.homeWrapperNavHost(
    currentTabSelected: Int,
    rootNavController: NavHostController,
    tabHomeNavController: NavHostController,
    tabSettingNavController: NavHostController
) {

print("currentTabSelected sdfsfsdf ${currentTabSelected}")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .alpha(if (currentTabSelected == 0) 1f else 0f)
    ) {
        NavHost(
            navController = tabHomeNavController,
            startDestination = ScreenRouter.HomeScreenRoute
        ) {
            homeTabGraph(tabHomeNavController, tabSettingNavController, rootNavController)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .alpha(if (currentTabSelected == 1) 1f else 0f)
    ) {
        NavHost(
            navController = tabSettingNavController,
            startDestination = ScreenRouter.SettingTabRoute
        ) {
            settingTabGraph(tabHomeNavController, tabSettingNavController, rootNavController)
        }
    }
}