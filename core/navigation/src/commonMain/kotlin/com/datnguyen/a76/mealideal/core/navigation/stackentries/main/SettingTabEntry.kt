package com.datnguyen.a76.mealideal.core.navigation.stackentries.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator
import org.koin.compose.koinInject

@Composable
fun tabSetting(appStackHost: AppStackHost, modifier: Modifier = Modifier.fillMaxSize()) {
    val settingTabScreen: ISettingTabScreen = koinInject()

    Children(
        stack = appStackHost.settingTabStackHost.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is ISettingTabNavigator -> settingTabScreen.getScreen(
                navController = childController,
                modifier = modifier,
            )
        }
    }
}