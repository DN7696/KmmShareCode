package com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter

interface IHomeTabFlowScreen {
    @Composable
    fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInHomeTabFlow: (ScreenRouter) -> Unit,
        goToScreenInSettingTabFlow: (ScreenRouter) -> Unit
    )
}

interface IHomeTabScreen : IHomeTabFlowScreen
interface IHomeTabDetailScreen : IHomeTabFlowScreen