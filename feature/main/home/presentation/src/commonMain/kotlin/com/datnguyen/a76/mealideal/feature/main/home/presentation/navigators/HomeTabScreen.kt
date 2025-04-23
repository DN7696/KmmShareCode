package com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeDetailScreenNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.chat.ChatScreen

class HomeTabScreen : IHomeTabScreen {
    @Composable
    override fun getScreen(navController: IHomeTabNavigator, modifier: Modifier) {
        Box(modifier = Modifier.background(AppTheme.Colors.background)) {
            ChatScreen(navController)
        }
    }
    @Composable
    override fun getDetailScreen(navController: IHomeDetailScreenNavigator, modifier: Modifier) {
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