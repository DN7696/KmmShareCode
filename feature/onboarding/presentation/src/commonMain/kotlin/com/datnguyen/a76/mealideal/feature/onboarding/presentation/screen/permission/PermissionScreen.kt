package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.permission

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.AlertDialog
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.KeyboardAwareScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.RequestPermissionScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SafeArea
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IPermissionScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator
import com.datnguyen.a76.mealideal.core.presentation.AppPermissionViewModel
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.PermissionsControllerFactory
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.location.LOCATION
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION
import kotlinx.coroutines.delay
import org.koin.compose.koinInject

class PermissionScreen: IPermissionScreen {

    @Composable
    override fun getScreen(
        navController: IPermissionNavigator,
        modifier: Modifier
    ) {
                val factory: PermissionsControllerFactory = rememberPermissionsControllerFactory()
        val controller: PermissionsController =
            remember(factory) { factory.createPermissionsController() }
        val lifecycleOwner = LocalLifecycleOwner.current
        val permissionDataSetting: SettingsFactory = koinInject()

        val appPermissionViewModel = AppPermissionViewModel.createThisViewModelInstance(
            controller, permissionDataSetting, "PermissionScreenKey"
        )
        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                if (event == Lifecycle.Event.ON_RESUME) {
                    appPermissionViewModel.checkCurrentPermissionState()
                }
            }
            lifecycleOwner.lifecycle.addObserver(observer)
            onDispose {
                lifecycleOwner.lifecycle.removeObserver(observer)
            }
        }
        BindEffect(controller)

        val permissionStates by appPermissionViewModel.permissionStates.collectAsState()
        val allPermissionsGranted = appPermissionViewModel.areAllPermissionsGranted()
        val showPermissionDialog by appPermissionViewModel.showPermissionDialog.collectAsState()
        val showPermissionUI by appPermissionViewModel.showPermissionUI.collectAsState()
        println("sdfsdf allPermissionsGranted=${allPermissionsGranted}")
        println("sdfsdf showPermissionDialog=${showPermissionDialog}")
        println("sdfsdf showPermissionUI=${showPermissionUI}")
        Box(modifier = Modifier.fillMaxSize().background(AppTheme.Colors.background)) {
            KeyboardAwareScreen {
                SafeArea {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AnimatedVisibility(
                            visible = showPermissionDialog == false && (allPermissionsGranted || showPermissionUI == false),
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            LoadingScreen()
                            LaunchedEffect(Unit) {
                                delay(1000)
                                navController.onGoToOnboarding()
                            }
                        }

                        AnimatedVisibility(
                            visible = showPermissionUI == true,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            RequestPermissionScreen(
                                onRequestPermissions = {
                                    appPermissionViewModel.provideOrRequestPermission(Permission.REMOTE_NOTIFICATION)
                                    appPermissionViewModel.provideOrRequestPermission(Permission.LOCATION)
                                },
                                onSkip = {
                                    appPermissionViewModel.onPermissionDialogCancel()
                                }
                            )
                        }

                        if (showPermissionDialog == true && showPermissionUI != true) {
                            AlertDialog(
                                onDismissRequest = { appPermissionViewModel.onPermissionDialogCancel() },
                                title = { Text(appString(SharedRes.strings.permission_dialog_title)) },
                                text = { Text(appString(SharedRes.strings.permission_dialog_text)) },
                                confirmButton = {
                                    TextButton(onClick = { appPermissionViewModel.onPermissionDialogConfirm() }) {
                                        Text(appString(SharedRes.strings.permission_dialog_confirm))
                                    }
                                },
                                dismissButton = {
                                    TextButton(onClick = { appPermissionViewModel.onPermissionDialogCancel() }) {
                                        Text(appString(SharedRes.strings.permission_dialog_cancel))
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}