package com.datnguyen.a76.mealideal.core.navigation.homeWrapper

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

interface IHomeWrapperScreen {
    @Composable
    fun getScreen(
        currentTabIndex: Int,
        onTabIndexChange: (Int) -> Unit,
        homeWrapperNavHost: @Composable () -> Unit)
}