package com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabSetting


import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import org.koin.compose.koinInject

fun NavGraphBuilder.settingTabGraph(
    homeTabNavController: NavController,
    settingTabNavController: NavController,
    rootNavController: NavController
) {

    composable<ScreenRouter.SettingTabRoute> {
        val settingTabScreen: ISettingTabScreen = koinInject()
        settingTabScreen.getScreen(rootNavController, homeTabNavController, settingTabNavController)
    }
}