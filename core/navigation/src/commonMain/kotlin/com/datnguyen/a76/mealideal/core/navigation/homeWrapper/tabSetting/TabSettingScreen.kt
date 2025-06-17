package com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabSetting

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter

interface ISettingTabFlowScreen {
    @Composable
    fun getScreen(
        rootNavController: NavController,
        tabHomeNavController: NavController,
        tabSettingNavController: NavController
    )
}

interface ISettingTabScreen : ISettingTabFlowScreen
interface ISettingTabDetailScreen : ISettingTabFlowScreen