package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.AlertDialog
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.throttleClick
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.CommonBottomSheet
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.AgeDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.EatingHistoryDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.GenderDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.HealthDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.HobbiesDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.LocationDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.WeatherDetailContent
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.model.MetricDataUiItem
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.state.OnboardingSuccessDataState
import org.koin.compose.viewmodel.koinViewModel
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.CommonDialog
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.presentation.AppPermissionViewModel
import com.datnguyen.a76.mealideal.core.presentation.LocationViewModel
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.utils.displayName
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.PermissionsControllerFactory
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.location.LOCATION
import org.koin.compose.koinInject

class OnboardingScreen : IOnboardingScreen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun getScreen(navController: IOnboardingNavigator, modifier: Modifier) {
        val viewModel: OnboardingViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()
        var showExplainDialog by rememberSaveable { mutableStateOf(true) }
        var showSkipWarningDialog by rememberSaveable { mutableStateOf(false) }
//        val lifecycleOwner = LocalLifecycleOwner.current
        val factory: PermissionsControllerFactory = rememberPermissionsControllerFactory()
        val controller: PermissionsController =
            remember(factory) { factory.createPermissionsController() }
        val permissionDataSetting: SettingsFactory = koinInject()

        val appPermissionViewModel: AppPermissionViewModel =
            androidx.lifecycle.viewmodel.compose.viewModel {
                AppPermissionViewModel(controller, permissionDataSetting)
            }
        val locationViewModel: LocationViewModel = koinViewModel()

        val sheetState = remember {
            object {
                var bottomSheetState: SheetState? = null
            }
        }

        if (showExplainDialog) {
            CommonDialog(
                messageId = SharedRes.strings.metric_explain,
                onDismiss = { showExplainDialog = false }
            )
        }

        if (showSkipWarningDialog) {
            CommonDialog(
                messageId = SharedRes.strings.metric_warning,
                onDismiss = { showSkipWarningDialog = false },
                onConfirm = {
                    viewModel.completeOnboarding()
                }
            )
        }

        when (state) {
            is BaseScreenState.Loading -> {
                LoadingScreen()
            }

            is BaseScreenState.Success -> {
                val data = (state as BaseScreenState.Success<OnboardingSuccessDataState>).data
                val isLocationPermissionAllowed by produceState(initialValue = false) {
                    value = appPermissionViewModel.isLocationPermissionAllow()
                    // Optional: Listen for changes
                    snapshotFlow { appPermissionViewModel.permissionStates.value }
                        .collect {
                            value = appPermissionViewModel.isLocationPermissionAllow()

                            if (value) {
                                locationViewModel.getCurrentLocation()
                            }
                        }
                }

                Box(
                    modifier = Modifier.fillMaxSize().background(AppTheme.Colors.background)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(top = 48.dp)
                    ) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            // Key for recompose
                            items(
                                data.availableMetrics.filter {
                                    if (it.metricData.type == MetricType.Location) {
                                        // Chưa allow per mới show item để setup
                                        isLocationPermissionAllowed.not()
                                    } else {
                                        true
                                    }
                                },
                                key = { it.metricData.type }) { metricUiItem ->
                                MetricTag(
                                    metricUiItem = metricUiItem,
                                    isSelected = data.isThisMetricSelected(metricUiItem),
                                    onToggle = { viewModel.toggleMetric(metricUiItem) }
                                )
                            }
                        }
                    }

                    PrimaryButton(
                        text = appString(SharedRes.strings.onboarding_continue_button),
                        onClick = { viewModel.completeOnboarding() },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(16.dp)
                            .padding(bottom = 16.dp),
                        enabled = data.isSelectedAtLeastOneMetric()
                    )

                    TextButton(
                        onClick = { showSkipWarningDialog = true },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = appString(SharedRes.strings.permission_skip_button),
                            color = AppTheme.Colors.primary
                        )
                    }

                    // Bottom sheet cho metric detail
                    if (data.showingDetailMetric != null) {
                        if (sheetState.bottomSheetState == null) {
                            sheetState.bottomSheetState = rememberModalBottomSheetState(
                                skipPartiallyExpanded = true,
                                confirmValueChange = { targetValue ->
                                    when (targetValue) {
                                        SheetValue.Hidden -> {
                                            if (!viewModel.isSheetLoadingState()) {
                                                viewModel.hideMetricDetailSheet()
                                                true
                                            } else {
                                                false
                                            }
                                        }

                                        SheetValue.Expanded -> true
                                        SheetValue.PartiallyExpanded -> false
                                    }
                                }
                            )
                        }

                        MetricDetailSheet(
                            sheetState.bottomSheetState!!,
                            metricUiItem = data.showingDetailMetric,
                            isSheetLoading = data.isSheetLoading,
                            onUpdate = { viewModel.updateMetricDetail(it) },
                            onDismiss = {
                                viewModel.hideMetricDetailSheet()
                            },
                            onSheetShown = {
                                viewModel.onSheetShown()
                            },
                            onClearMetricSetting = {
                                viewModel.resetAndUnselectedThisMetrics(it)
                            },
                            onRequestLocationPermission = {
                                appPermissionViewModel.provideOrRequestPermission(Permission.LOCATION)
                            }
                        )
                    }
                }
            }

            is BaseScreenState.Error -> {
                ErrorScreen(
                    errorStringResId = (state as BaseScreenState.Error).messageErrorResId,
                    onRetry = { viewModel.loadInitialState() }
                )
            }
        }
    }
}

@Composable
private fun MetricTag(
    metricUiItem: MetricDataUiItem,
    isSelected: Boolean,
    onToggle: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .throttleClick(onClick = onToggle),
        shape = AppTheme.Shapes.medium,
        color = if (isSelected) AppTheme.Colors.primary
        else AppTheme.Colors.surface
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(painter = appLocalImagePainter(SharedRes.images.car_black), "")
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = metricUiItem.metricData.displayName(),
                style = AppTheme.Typography.body2,
                color = if (isSelected) AppTheme.Colors.onPrimary
                else AppTheme.Colors.onSurface
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MetricDetailSheet(
    bottomSheetState: SheetState,
    metricUiItem: MetricDataUiItem,
    isSheetLoading: Boolean,
    onUpdate: (MetricData) -> Unit,
    onClearMetricSetting: (MetricDataUiItem) -> Unit,
    onDismiss: () -> Unit,
    onSheetShown: () -> Unit,
    onRequestLocationPermission: () -> Unit = {}
) {
    var showExplainDialog by remember { mutableStateOf(false) }
    if (showExplainDialog) {
        CommonDialog(
            messageId = SharedRes.strings.clear_metric_confirmation,
            onConfirm = {
                showExplainDialog = false
                onClearMetricSetting(metricUiItem)
            },
            onDismiss = {
                showExplainDialog = false
            }
        )
    }

    CommonBottomSheet(
        bottomSheetState = bottomSheetState,
        isVisible = true,
        canDismiss = !isSheetLoading,
        onDismiss = {
            onDismiss()
        },
        onSheetShown = {
            onSheetShown()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            AnimatedVisibility(
                visible = metricUiItem.metricData.isMetricHasSetting(),
                modifier = Modifier.align(Alignment.End).padding(bottom = 16.dp),
                content = {
                    Row(
                        modifier = Modifier
                            .align(Alignment.End)
                            .clickableWithRipple { showExplainDialog = true }
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = appString(SharedRes.strings.clear_metric_text),
                            style = MaterialTheme.typography.labelMedium,
                            color = AppTheme.Colors.primary
                        )
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Clear Metrics selections",
                            tint = AppTheme.Colors.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                })

            when (metricUiItem.metricData) {
                is AgeMetrics -> AgeDetailContent(
                    inputData = metricUiItem.metricData,
                    onAgeMetricUpdate = {
                        onUpdate(it)
                    }
                )

                is GenderMetrics -> GenderDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is LocationMetrics -> LocationDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) },
                    onLocationPermissionRequest = onRequestLocationPermission
                )

                is HealthMetrics -> HealthDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is HobbiesMetrics -> HobbiesDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )
            }
        }
    }
}