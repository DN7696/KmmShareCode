package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabHome.IHomeTabScreen
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home.HomeScreen

class HomeTabScreen : IHomeTabScreen {
    @Composable
    override fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInHomeTabFlow: (ScreenRouter) -> Unit,
        goToScreenInSettingTabFlow: (ScreenRouter) -> Unit
    ) {
        HomeScreen()
    }

}

class HomeTabDetailScreen: IHomeTabDetailScreen {
    @Composable
    override fun getScreen(
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInHomeTabFlow: (ScreenRouter) -> Unit,
        goToScreenInSettingTabFlow: (ScreenRouter) -> Unit
    ) {
        var messageText by rememberSaveable {
            mutableStateOf("")
        }

        Column {
            Text("detail in tab home screen")

            SimpleOutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                placeholder = "Type a message..."
            )
        }
    }
}