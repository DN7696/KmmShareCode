package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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

class OnboardingScreen : IOnboardingScreen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun getScreen(navController: IOnboardingNavigator, modifier: Modifier) {
        val viewModel: OnboardingViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()

        val sheetState = remember {
            object {
                var bottomSheetState: SheetState? = null
            }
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
                        modifier = Modifier.fillMaxSize()
                    ) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(16.dp)
                        ) {
                            // Key for recompose
                            items(
                                data.availableMetrics,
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
                text = metricUiItem.metricData.type.toString(),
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
    onDismiss: () -> Unit,
    onSheetShown: () -> Unit
) {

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
            when (metricUiItem.metricData) {
                is MetricData.Age -> AgeDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = {
                        onUpdate(it)
                    }
                )

                is MetricData.Gender -> GenderDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is MetricData.Location -> LocationDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is MetricData.Health -> HealthDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is MetricData.Weather -> WeatherDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is MetricData.EatingHistory -> EatingHistoryDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )

                is MetricData.Hobbies -> HobbiesDetailContent(
                    data = metricUiItem.metricData,
                    onUpdate = { onUpdate(it) }
                )
            }
        }
    }
}