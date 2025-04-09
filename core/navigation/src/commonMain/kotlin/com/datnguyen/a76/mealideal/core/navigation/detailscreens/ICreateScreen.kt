package com.datnguyen.a76.mealideal.core.navigation.detailscreens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.IAppScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigator

interface ICreateScreen: IAppScreen {
    @Composable
    fun getScreen(navController: ICreateNavigator, modifier: Modifier)
}