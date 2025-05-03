package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.AppShapeIcon
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.presentation.AppPermissionViewModel
import com.datnguyen.a76.mealideal.core.presentation.LocationViewModel
import com.datnguyen.a76.mealideal.core.presentation.utils.openAppSettings
import com.datnguyen.a76.mealideal.core.presentation.utils.openLocationServiceSettings
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionState
import dev.icerock.moko.permissions.location.LOCATION
import org.koin.compose.viewmodel.koinViewModel

/**
 * Riêng thằng AppPermission phải tạo chay
 * Và đồng thời không được tao trong BottomSheet như này
 *
 * Buộc phải pass ở ngoài vào như issue này
 * https://github.com/icerockdev/moko-permissions/issues/140
 */
@Composable
fun LocationDetailContent(
    data: LocationMetrics,
    onUpdate: (LocationMetrics) -> Unit,
    appPermissionViewModel: AppPermissionViewModel,
    modifier: Modifier = Modifier,
    viewModel: LocationViewModel = koinViewModel(),
    locationViewModel: LocationViewModel = koinViewModel()
) {

    val isLocationServiceEnabled = locationViewModel.locationServiceEnable.collectAsState()
    val locationPermissionStatus by appPermissionViewModel.locationPermissionStatus.collectAsState()
    val currentRealTimeLocation by viewModel.currentLocation.collectAsState()
    val locationAddress by viewModel.locationAddress.collectAsState()
    val latestLocationFromMetrics = data.getCurrentLocationInMetrics()

    // Lan dau click request -> denied and do not ask again
    // Se khong show setting ngay
    // Lan 2 se show
    var isTheFirstTimeReceiveDeniedAlwaysPermission by rememberSaveable { mutableStateOf(true) }

    val latestLocationCombination by remember(currentRealTimeLocation, latestLocationFromMetrics) {
        derivedStateOf {
            currentRealTimeLocation ?: latestLocationFromMetrics
        }
    }

    val latestLocationStringDisplayCombination by remember(
        locationAddress,
        latestLocationFromMetrics
    ) {
        derivedStateOf {
            locationAddress ?: latestLocationFromMetrics
        }
    }
    var isOpenLocationSettingInDeviceScreen by rememberSaveable { mutableStateOf(false) }
    var isOpenLAppSettingInDeviceScreen by rememberSaveable { mutableStateOf(false) }
    var isClickRequestLocationByUser by rememberSaveable { mutableStateOf(false) }

    var approximateLocationByManually by rememberSaveable { mutableStateOf(data.approximateLocation) }

    LaunchedEffect(Unit) {
        locationViewModel.isLocationEnableCheck()
        appPermissionViewModel.checkCurrentPermissionState()
        isOpenLocationSettingInDeviceScreen = false
        isOpenLAppSettingInDeviceScreen = false

        appPermissionViewModel.locationPermissionStatus.collect {
            if (isClickRequestLocationByUser == true) {
                handleLocationRequest(
                    locationPermissionStatus = locationPermissionStatus,
                    isLocationServiceEnabled = isLocationServiceEnabled.value,
                    onRequestLocationPermission = {
                        appPermissionViewModel.provideOrRequestPermission(Permission.LOCATION)
                    },
                    onRequestLocationService = {
                        isOpenLocationSettingInDeviceScreen = true
                    },
                    onRequestAppSetting = {
                        if (isTheFirstTimeReceiveDeniedAlwaysPermission) {
                            isTheFirstTimeReceiveDeniedAlwaysPermission = false
                        } else {
                            isOpenLAppSettingInDeviceScreen = true
                        }
                    },
                    onGetCurrentLocation = {
                        locationViewModel.getCurrentLocation()
                    }
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        // Listen for changes -> update back to card selection = true
        viewModel.currentLocation.collect {
            if (it != null) {
                onUpdate(
                    data.apply {
                        this.locationName = locationAddress
                        this.latitude = it.coordinates.latitude
                        this.longitude = it.coordinates.longitude
                    }
                )
            }
        }
    }


    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                isOpenLocationSettingInDeviceScreen = false
                isOpenLAppSettingInDeviceScreen = false
                appPermissionViewModel.checkCurrentPermissionState()
                locationViewModel.isLocationEnableCheck()
                if (locationPermissionStatus == PermissionState.Granted) {
                    viewModel.getCurrentLocation()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    if (isOpenLocationSettingInDeviceScreen) {
        openLocationServiceSettings()
    }

    if (isOpenLAppSettingInDeviceScreen && isTheFirstTimeReceiveDeniedAlwaysPermission.not()) {
        openAppSettings()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Description text
        Text(
            text = appString(SharedRes.strings.location_description),
            style = AppTheme.Typography.body1,
            color = AppTheme.Colors.onSurface
        )

        // Location permission section
        AnimatedVisibility(
            visible = latestLocationCombination == null,
            content = {
                PrimaryButton(
                    onClick = {
                        isClickRequestLocationByUser = true
                        handleLocationRequest(
                            locationPermissionStatus = locationPermissionStatus,
                            isLocationServiceEnabled = isLocationServiceEnabled.value,
                            onRequestLocationPermission = {
                                appPermissionViewModel.provideOrRequestPermission(Permission.LOCATION)
                            },
                            onRequestLocationService = {
                                isOpenLocationSettingInDeviceScreen = true
                            },
                            onRequestAppSetting = {
                                if (isTheFirstTimeReceiveDeniedAlwaysPermission) {
                                    isTheFirstTimeReceiveDeniedAlwaysPermission = false
                                } else {
                                    isOpenLAppSettingInDeviceScreen = true
                                }
                            },
                            onGetCurrentLocation = {
                                locationViewModel.getCurrentLocation()
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = AppTheme.Colors.onSurface
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = appString(SharedRes.strings.location_permission_title),
                        color = AppTheme.Colors.onSurface
                    )
                }
            }
        )

        // Manual location input section
        AnimatedVisibility(
            visible = latestLocationCombination == null,
            content = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = appString(SharedRes.strings.location_manual_description),
                        style = AppTheme.Typography.body2,
                        color = AppTheme.Colors.primary
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SimpleOutlinedTextField(
                            value = approximateLocationByManually ?: "",
                            onValueChange = {
                                approximateLocationByManually = it
                            },
                            label = appString(SharedRes.strings.location_input_hint),
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        AnimatedVisibility(
                            visible = approximateLocationByManually.isNullOrBlank().not()
                        ) {
                            AppShapeIcon(
                                icon = Icons.Default.Check,
                                onClick = { onUpdate(data.copy(approximateLocation = approximateLocationByManually)) },
                            )
                        }
                    }
                }
            }
        )

        // Current location card
        AnimatedVisibility(
            visible = latestLocationStringDisplayCombination.isNullOrBlank().not(),
            content = {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = AppTheme.Colors.primary.copy(alpha = 0.1f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = AppTheme.Colors.primary
                        )
                        Column {
                            Text(
                                text = appString(SharedRes.strings.current_location_title),
                                color = AppTheme.Colors.onSurface
                            )
                            Text(
                                text = latestLocationStringDisplayCombination
                                    ?: appString(SharedRes.strings.empty_location_title),
                                color = AppTheme.Colors.onSurface
                            )
                        }
                    }
                }
            }
        )
    }
}

private fun handleLocationRequest(
    locationPermissionStatus: PermissionState?,
    isLocationServiceEnabled: Boolean,
    onRequestLocationPermission: () -> Unit,
    onRequestLocationService: () -> Unit,
    onRequestAppSetting: () -> Unit,
    onGetCurrentLocation: () -> Unit
) {

    // Check per & request
    if (locationPermissionStatus != PermissionState.Granted && locationPermissionStatus != PermissionState.DeniedAlways) {
        println("sdfsdf 1111 ${locationPermissionStatus}")
        onRequestLocationPermission.invoke()
        return
    }

    // Check per DeniedAlways -> open setting
    if (locationPermissionStatus == PermissionState.DeniedAlways) {
        println("sdfsdf 22222 ${locationPermissionStatus}")
        onRequestAppSetting.invoke()
        return
    }

    // If per ok -> check service enable
    if (isLocationServiceEnabled.not()) {
        println("sdfsdf 333 ${isLocationServiceEnabled}")
        onRequestLocationService.invoke()
        return
    }

    println("sdfsdf 4444")
    // Request get location if all conditions met
    onGetCurrentLocation.invoke()
}