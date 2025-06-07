package com.datnguyen.a76.mealideal.core.navigation.auth

import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter

interface IAuthFlowScreen {
    @Composable
    fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInAuthFlow: (ScreenRouter) -> Unit
    )
}

interface ILoginScreen : IAuthFlowScreen
interface IRegisterScreen : IAuthFlowScreen