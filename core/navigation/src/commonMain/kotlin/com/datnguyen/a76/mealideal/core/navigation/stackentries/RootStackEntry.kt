package com.datnguyen.a76.mealideal.core.navigation.stackentries

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.stackentries.main.MainWrapperStackEntry
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationAuthStateFactory
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import org.koin.compose.koinInject

@Composable
fun RootStackEntry(
    appStackHost: AppStackHost,
    authStateFactory: INavigationAuthStateFactory,
    onboardingStateFactory: INavigationOnboardingStateFactory,
    modifier: Modifier = Modifier,
) {
    var authState by rememberSaveable { mutableStateOf(authStateFactory.isAuthenticated()) }
    var onBoardingState by rememberSaveable { mutableStateOf(onboardingStateFactory.isOnboarded()) }

    LaunchedEffect(Unit) {
        authStateFactory.observeAuthState { isAuthenticated ->
            authState = isAuthenticated
        }
        onboardingStateFactory.observeOnboardingState { isOnboarded ->
            onBoardingState = isOnboarded
        }
    }

//    if (!authState) {
    if (false) {
        AuthStackEntry(
            component = appStackHost.authStackHost,
            modifier = modifier
        )
//    } else if (!onBoardingState) {
    } else if (false) {
        OnboardingStackEntry(
            component = appStackHost.onBoardingStackHost,
            modifier = modifier
        )
    } else {
        val listScreen: IListScreen = koinInject()
        val detailScreen: IDetailScreen = koinInject()
        val createScreen: ICreateScreen = koinInject()

        Children(
            stack = appStackHost.rootStackHost.stackNavObservable,
            modifier = modifier,
            animation = stackAnimation(slide()),
        ) {
            when (val childController = it.instance) {
                is IDetailNavigator -> detailScreen.getScreen(
                    navController = childController,
                    modifier = Modifier.fillMaxSize(),
                )

                is IListNavigator -> listScreen.getScreen(
                    navController = childController,
                    modifier = Modifier.fillMaxSize(),
                )

                is ICreateNavigator -> createScreen.getScreen(
                    navController = childController,
                    modifier = Modifier.fillMaxSize(),
                )

                else -> MainWrapperStackEntry(appStackHost, modifier)
            }
        }
    }
}