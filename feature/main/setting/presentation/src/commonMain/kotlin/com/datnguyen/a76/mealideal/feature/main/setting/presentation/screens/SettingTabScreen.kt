package com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.RadioButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.radioButtonColors
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.tabSetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigateSingleTopTo
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.state.SettingSuccessDataState
import org.koin.compose.viewmodel.koinViewModel

class SettingTabScreen : ISettingTabScreen {

    @Composable
    override fun getScreen(
        rootNavController: NavController,
        tabHomeNavController: NavController,
        tabSettingNavController: NavController
    ) {
        val viewModel: SettingViewModel = koinViewModel()
        val appSetting by viewModel.state.collectAsState()


        LaunchedEffect(appSetting) {
            if (appSetting is BaseScreenState.Success) {
                val data = (appSetting as BaseScreenState.Success<SettingSuccessDataState>).data
                if (data.isLoggedOut) {
                    rootNavController.navigate(ScreenRouter.AuthFlowEntryRoute) {
                        popUpTo<ScreenRouter.HomeWrapperFlowEntryRoute> {
                            inclusive = true
                        }
                    }
                }
            }
        }
        Box {
            when (appSetting) {
                is BaseScreenState.Loading -> {
                    LoadingScreen()
                }

                is BaseScreenState.Success -> {
                    val data = (appSetting as BaseScreenState.Success<SettingSuccessDataState>).data
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        // Header row with title and menu icon
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Theme Settings",
                                style = AppTheme.Typography.h1
                            )

                            // Menu icon
                            Box(modifier = Modifier.wrapContentSize(Alignment.TopEnd)) {
                                IconButton(
                                    onClick = { viewModel.toggleMenu() },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "More options",
                                        tint = AppTheme.Colors.onBackground
                                    )
                                }

                                // Dropdown menu
                                DropdownMenu(
                                    expanded = data.showMenu,
                                    onDismissRequest = { viewModel.hideMenu() },
                                    modifier = Modifier.background(AppTheme.Colors.surface)
                                ) {
                                    MenuItem(
                                        icon = Icons.Default.ExitToApp,
                                        text = appString(SharedRes.strings.login_sign_out),
                                        onClick = { viewModel.logout() }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        ThemeOption(
                            title = "Light Theme",
                            isSelected = data.appSettings.theme == AppThemeSetting.Light,
                            onClick = { viewModel.updateThemeMode(AppThemeSetting.Light) }
                        )

                        ThemeOption(
                            title = "Dark Theme",
                            isSelected = data.appSettings.theme == AppThemeSetting.Dark,
                            onClick = { viewModel.updateThemeMode(AppThemeSetting.Dark) }
                        )

                        ThemeOption(
                            title = "System Default",
                            isSelected = data.appSettings.theme == AppThemeSetting.System,
                            onClick = { viewModel.updateThemeMode(AppThemeSetting.System) }
                        )
                    }
                }

                is BaseScreenState.Error -> {
                    ErrorScreen(
                        errorStringResId = (appSetting as BaseScreenState.Error).messageErrorResId,
                        onRetry = { viewModel.loadInitialState() }
                    )
                }
            }
        }
    }
}

@Composable
private fun MenuItem(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit
) {
    DropdownMenuItem(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AppTheme.Colors.onSurface
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = text,
                color = AppTheme.Colors.onSurface
            )
        }
    }
}

@Composable
private fun ThemeOption(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickableWithRipple(onClickAction = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = radioButtonColors
        )
        Text(
            text = title,
            modifier = Modifier.padding(start = 16.dp),
            color = AppTheme.Colors.onBackground
        )
    }
}