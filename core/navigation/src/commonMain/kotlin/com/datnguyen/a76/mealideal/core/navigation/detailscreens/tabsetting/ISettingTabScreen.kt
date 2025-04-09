package com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.IAppScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator

interface ISettingTabScreen: IAppScreen {
    @Composable
    fun getScreen(navController: ISettingTabNavigator, modifier: Modifier)
}