package com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.IAppScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeDetailScreenNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator

interface IHomeTabScreen: IAppScreen {
    @Composable
    fun getScreen(navController: IHomeTabNavigator, modifier: Modifier)
    @Composable
    fun getDetailScreen(navController: IHomeDetailScreenNavigator, modifier: Modifier)
}