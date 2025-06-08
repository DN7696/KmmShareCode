package com.datnguyen.a76.mealideal.core.navigation.splash

import androidx.compose.runtime.Composable

interface ISplashScreen {
    @Composable
    fun getScreen(
        onGoToAuthFlow: () -> Unit,
        onGoToOnboardingFlow: () -> Unit,
        onGoToMainFlow: () -> Unit,
    )
}
