package com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.IAppScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator

interface ILoginScreen: IAppScreen {
    @Composable
    fun getScreen(navController: ILoginNavigator, modifier: Modifier)
}