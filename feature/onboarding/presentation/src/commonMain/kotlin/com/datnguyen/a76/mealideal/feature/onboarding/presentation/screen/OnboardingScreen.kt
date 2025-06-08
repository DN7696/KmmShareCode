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
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.throttleClick
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.CommonBottomSheet
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.CommonDialog
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.presentation.AppPermissionViewModel
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.AgeDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.GenderDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.HealthDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.HobbiesDetailContent
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.LocationDetailContent
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.model.MetricDataUiItem
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.state.OnboardingSuccessDataState
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.PermissionsControllerFactory
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

class OnboardingScreen : IOnboardingScreen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun getScreen(
        screenParams: String?,
        rootNavController: NavController
    ) {
        val viewModel: OnboardingViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()
        var showExplainDialog by rememberSaveable { mutableStateOf(true) }
        var showSkipWarningDialog by rememberSaveable { mutableStateOf(false) }

        var selectedCountryName = screenParams ?: ""

        val factory: PermissionsControllerFactory = rememberPermissionsControllerFactory()
        val controller: PermissionsController = factory.createPermissionsController()
        val appPermissionViewModel = AppPermissionViewModel.createThisViewModelInstance(
            controller, "LocationDetailContentScreenKey"
        )
        BindEffect(controller)

        val sheetState = remember {
            object {
                var bottomSheetState: SheetState? = null
            }
        }

        LaunchedEffect(state) {
            state.doOnSuccessState {
                if (it.data.isPassOnBoarding) {
                    rootNavController.navigate(ScreenRouter.HomeWrapperFlowEntryRoute) {
                        popUpTo(ScreenRouter.OnboardingFlowEntryRoute) { inclusive = true }
                    }
                }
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
                    viewModel.completeOnboarding(selectedCountryName)
                }
            )
        }

        when (state) {
            is BaseScreenState.Loading -> {
                LoadingScreen()
            }

            is BaseScreenState.Success -> {
                val data = (state as BaseScreenState.Success<OnboardingSuccessDataState>).data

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
//                                    if (it.metricData.type == MetricType.Location) {
//                                        // Chưa allow per mới show item để setup
//                                        isLocationPermissionAllowed.not()
//                                    } else {
//                                        true
//                                    }

                                    true
                                },
                                key = { it.metricData.type }) { metricUiItem ->
                                MetricTag(
                                    metricUiItem = metricUiItem,
                                    isSelected = data.isThisMetricSelected(metricUiItem),
                                    onToggle = { viewModel.toggleMetric(metricUiItem) },
                                    onGetUiText = {
                                        viewModel.getTextDisplayForObject(it)
                                    }
                                )
                            }
                        }
                    }

                    PrimaryButton(
                        text = appString(SharedRes.strings.onboarding_continue_button),
                        onClick = { viewModel.completeOnboarding(selectedCountryName) },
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
                            appPermissionViewModel = appPermissionViewModel,
                            onGetUiText = {
                                viewModel.getTextDisplayForObject(it)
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
    onToggle: () -> Unit,
    onGetUiText: (Any) -> String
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
                text = onGetUiText(metricUiItem.metricData),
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
    onGetUiText: (Any) -> String,
    appPermissionViewModel: AppPermissionViewModel
) {
    val coroutineScope = rememberCoroutineScope()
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
                    },
                    onGetUiText = onGetUiText
                )

                is GenderMetrics -> GenderDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) },
                    onGetUiText = onGetUiText
                )

                is LocationMetrics -> LocationDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) },
                    onCloseSheet = {
                        coroutineScope.launch {
                            bottomSheetState.hide()
                        }
                    },
                    appPermissionViewModel = appPermissionViewModel,
                    onGetUiText = onGetUiText
                )

                is HealthMetrics -> HealthDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) },
                    onGetUiText = onGetUiText
                )

                is HobbiesMetrics -> HobbiesDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) },
                    onGetUiText = onGetUiText
                )
            }
        }
    }
}