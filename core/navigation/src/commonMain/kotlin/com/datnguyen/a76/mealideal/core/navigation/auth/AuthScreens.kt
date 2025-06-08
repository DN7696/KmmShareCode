package com.datnguyen.a76.mealideal.core.navigation.auth

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

interface IAuthFlowScreen {
    @Composable
    fun getScreen(
        rootNavController: NavController
    )
}

interface ILoginScreen : IAuthFlowScreen
interface IRegisterScreen : IAuthFlowScreen