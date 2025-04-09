package com.datnguyen.a76.mealideal.core.navigation.stackentries.main

import androidx.compose.animation.AnimatedVisibility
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

//    val isMainScreenVisible by remember(isMediumExpandedWWSC) {
//        derivedStateOf {
//            navigationItem != null
//        }
//    }
//    val isBottomBarVisible by remember(isMediumExpandedWWSC) {
//        derivedStateOf {
//            if (!isMediumExpandedWWSC) {
//                navigationItem != null
//            } else {
//                false
//            }
//        }
//    }

    Column(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(
            modifier = Modifier.weight(1f),
            visible = navigationItem.route == Routes.Home.route,
            enter = slideInHorizontally(
                // Slide in from the bottom
                initialOffsetX = { fullHeight -> fullHeight }
            ),
            exit = slideOutHorizontally(
                // Slide out to the bottom
                targetOffsetX = { fullHeight -> fullHeight }
            )
        ) {
            tabHome(appStackHost)
        }
        AnimatedVisibility(
            modifier = Modifier.weight(1f),
            visible = navigationItem.route == Routes.Setting.route,
            enter = slideInHorizontally(
                // Slide in from the bottom
                initialOffsetX = { fullHeight -> fullHeight }
            ),
            exit = slideOutHorizontally(
                // Slide out to the bottom
                targetOffsetX = { fullHeight -> fullHeight }
            )
        ) {
            tabSetting(appStackHost)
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
