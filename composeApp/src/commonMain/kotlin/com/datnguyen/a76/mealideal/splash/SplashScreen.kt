package com.datnguyen.a76.mealideal.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.navigation.splash.ISplashScreen
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import org.koin.compose.viewmodel.koinViewModel

class SplashScreen : ISplashScreen {

    @Composable
    override fun getScreen(
        onGoToAuthFlow: () -> Unit,
        onGoToOnboardingFlow: () -> Unit,
        onGoToMainFlow: () -> Unit
    ) {

        val splashViewModel: SplashViewModel = koinViewModel()
        val appState by splashViewModel.state.collectAsState()

        LaunchedEffect(Unit) {
            splashViewModel.checkAppState()
        }

        LaunchedEffect(appState) {
            appState.doOnSuccessState { state ->
                when {
                    state.data.isLoggedIn && state.data.isPassOnboarding -> onGoToMainFlow()
                    state.data.isLoggedIn && !state.data.isPassOnboarding -> onGoToOnboardingFlow()
                    else -> onGoToAuthFlow()
                }
            }
        }

        Box(
            modifier = Modifier.Companion.fillMaxSize(),
            contentAlignment = Alignment.Companion.Center
        ) {
            Image(
                painter = appLocalImagePainter(SharedRes.images.car_black),
                contentDescription = null,
                modifier = Modifier.Companion.size(200.dp)
            )
        }
    }
}