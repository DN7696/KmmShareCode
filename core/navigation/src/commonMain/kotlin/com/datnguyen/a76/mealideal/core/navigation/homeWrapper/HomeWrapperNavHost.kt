package com.datnguyen.a76.mealideal.core.navigation.homeWrapper

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.homeTabGraph
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabSetting.settingTabGraph

@Composable
fun homeWrapperNavHost(
    currentTabSelected: Int,
    rootNavController: NavHostController,
    tabHomeNavController: NavHostController,
    tabSettingNavController: NavHostController
) {

    // Issue Registry
    // https://docs.google.com/document/d/15Xc7lBN9obIEOTo6AKBGn9JIxYD3Os2KQST2xEuny1k/edit?tab=t.0#heading=h.hmbagfq408j4
    // Save location registry for all tabs scope
    val savedStateHolder = rememberSaveableStateHolder()

    // AnimatedContent != AnimatedVisibility
    // AnimatedContent: only 1 composable with many contents
    // AnimatedVisibility: many composable
    AnimatedContent(
        targetState = currentTabSelected,
        transitionSpec = { fadeIn() togetherWith fadeOut() }
    ) { tabIndex ->
        when (tabIndex) {
            0 -> {
                savedStateHolder.SaveableStateProvider("home_tab") {
                    Box(modifier = Modifier.fillMaxSize()) {
                        NavHost(
                            navController = tabHomeNavController,
                            startDestination = ScreenRouter.HomeScreenRoute
                        ) {
                            homeTabGraph(tabHomeNavController, tabSettingNavController, rootNavController)
                        }
                    }
                }
            }
            1 -> {
                savedStateHolder.SaveableStateProvider("setting_tab") {
                    Box(modifier = Modifier.fillMaxSize()) {
                        NavHost(
                            navController = tabSettingNavController,
                            startDestination = ScreenRouter.SettingTabRoute
                        ) {
                            settingTabGraph(tabHomeNavController, tabSettingNavController, rootNavController)
                        }
                    }
                }
            }
        }
    }
}