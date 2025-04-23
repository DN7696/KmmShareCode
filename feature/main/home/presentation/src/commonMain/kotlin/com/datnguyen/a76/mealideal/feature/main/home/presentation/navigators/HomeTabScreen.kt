package com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.KeyboardAwareScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.ChatScreen

class HomeTabScreen : IHomeTabScreen {
    @Composable
    override fun getScreen(navController: IHomeTabNavigator, modifier: Modifier) {
        KeyboardAwareScreen {
            ChatScreen()
        }
    }
}