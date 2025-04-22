package com.datnguyen.a76.mealideal

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.setSingletonImageLoaderFactory
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.AppImageLoader
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.presentation.AppPermissionViewModel
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackentries.RootStackEntry
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppThemeProvider
import com.datnguyen.a76.mealideal.core.ui.SafeArea
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionState
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.PermissionsControllerFactory
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.location.LOCATION
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(appStackHost: AppStackHost) {
    AppThemeProvider {
        setSingletonImageLoaderFactory { context ->
            AppImageLoader.createImageLoader(context)
        }

        val factory: PermissionsControllerFactory = rememberPermissionsControllerFactory()
        val controller: PermissionsController =
            remember(factory) { factory.createPermissionsController() }
        val lifecycleOwner = LocalLifecycleOwner.current
        val permissionDataSetting: SettingsFactory = koinInject()

        val appPermissionViewModel: AppPermissionViewModel = viewModel {
            AppPermissionViewModel(controller, permissionDataSetting)
        }

        val appViewModel: AppViewModel = koinViewModel()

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

        SafeArea {
            Box(modifier = Modifier.fillMaxSize()) {
                AnimatedVisibility(
                    visible = showPermissionDialog == false && (allPermissionsGranted || showPermissionUI == false),
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    RootStackEntry(
                        appStackHost = appStackHost,
                        authStateFactory = getKoin().get(),
                        onboardingStateFactory = getKoin().get(),
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                AnimatedVisibility(
                    visible = showPermissionUI == true,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Notification Permission UI
                        PermissionRequestUI(
                            permissionType = Permission.REMOTE_NOTIFICATION,
                            state = permissionStates[Permission.REMOTE_NOTIFICATION]
                                ?: PermissionState.NotDetermined,
                            onRequestPermission = { appPermissionViewModel.provideOrRequestPermission(Permission.REMOTE_NOTIFICATION) },
                            onOpenSettings = { controller.openAppSettings() }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Location Permission UI
                        PermissionRequestUI(
                            permissionType = Permission.LOCATION,
                            state = permissionStates[Permission.LOCATION]
                                ?: PermissionState.NotDetermined,
                            onRequestPermission = { appPermissionViewModel.provideOrRequestPermission(Permission.LOCATION) },
                            onOpenSettings = { controller.openAppSettings() }
                        )
                    }
                }

                if (showPermissionDialog == true && showPermissionUI != true) {
                    AlertDialog(
                        onDismissRequest = { appPermissionViewModel.onPermissionDialogCancel() },
                        title = { Text("Permission Required") },
                        text = { Text("Some permissions are required for better experience. Would you like to grant them?") },
                        confirmButton = {
                            TextButton(onClick = { appPermissionViewModel.onPermissionDialogConfirm() }) {
                                Text("OK")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { appPermissionViewModel.onPermissionDialogCancel() }) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PermissionRequestUI(
    permissionType: Permission,
    state: PermissionState,
    onRequestPermission: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = when (permissionType) {
                Permission.REMOTE_NOTIFICATION -> "Notification Permission"
                Permission.LOCATION -> "Location Permission"
                else -> ""
            },
            style = AppTheme.Typography.h6
        )

        Spacer(modifier = Modifier.height(8.dp))

        when (state) {
            PermissionState.Granted -> {
                Text("Permission granted!")
            }

            PermissionState.NotDetermined,
            PermissionState.NotGranted -> {
                Button(onClick = onRequestPermission) {
                    Text("Request permission")
                }
            }

            else -> {
                Text("Permission was declined.")
                Button(onClick = onOpenSettings) {
                    Text("Open app settings")
                }
            }
        }
    }
}