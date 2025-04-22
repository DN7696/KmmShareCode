package com.datnguyen.a76.mealideal.core.navigation.stackentries.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackentries.main.bottomnav.BottomNavigationBar
import com.datnguyen.a76.mealideal.core.navigation.stackentries.main.bottomnav.Routes
import com.datnguyen.a76.mealideal.core.navigation.stackentries.main.bottomnav.navigationItemsLists

@Composable
fun MainWrapperStackEntry(
    appStackHost: AppStackHost,
    modifier: Modifier = Modifier,
) {

    var navigationItem by remember {
        mutableStateOf(navigationItemsLists.first())
    }
    var currentRoutes by remember {
        mutableStateOf(Routes.Home.route)
    }

    Column(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            Crossfade(
                targetState = navigationItem.route,
                modifier = Modifier.fillMaxSize(),
                animationSpec = tween(
                    durationMillis = 200,
                    easing = FastOutSlowInEasing
                )
            ) { route ->
                when (route) {
                    Routes.Home.route -> tabHome(appStackHost)
                    Routes.Setting.route -> tabSetting(appStackHost)
                }
            }
        }
        BottomNavigationBar(
            navigationItemsLists,
            currentRoutes,
            onItemClick = { navItem ->
                navigationItem = navItem
                currentRoutes = navItem.route
            }
        )
    }
}
