package com.datnguyen.a76.mealideal.core.navigation.stackentries

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator
import org.koin.compose.koinInject

@Composable
fun MainWrapperStackEntry(
    appStackHost: AppStackHost,
    modifier: Modifier = Modifier,
) {
    Row {
        tabSetting(appStackHost, modifier)
        tabHome(appStackHost, modifier.width(50.dp))
    }
}

@Composable
private fun tabHome(appStackHost: AppStackHost, modifier: Modifier = Modifier) {
    val homeTabScreen: IHomeTabScreen = koinInject()

    Children(
        stack = appStackHost.homeTabStackHost.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is IHomeTabNavigator -> homeTabScreen.getScreen(
                navController = childController,
                modifier = modifier,
            )
        }
    }
}

@Composable
private fun tabSetting(appStackHost: AppStackHost, modifier: Modifier = Modifier) {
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