package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen

import com.datnguyen.a76.mealideal.core.domain.extensions.replaceBy
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetInitialMetricsUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IOnboardingUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.model.MetricDataUiItem
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.state.OnboardingSuccessDataState

class OnboardingViewModel(
    private val onboardingStateFactory: INavigationOnboardingStateFactory,
    private val onboardingUseCase: IOnboardingUseCase,
    private val getInitialMetricsUseCase: IGetInitialMetricsUseCase
) : BaseViewModel<OnboardingSuccessDataState>() {

    init {
        loadInitialState()
    }

    fun loadInitialState() {
        appResultExecute(
            { getInitialMetricsUseCase() },
            onSuccess = { data ->
                updateState(
                    BaseScreenState.Success(
                        OnboardingSuccessDataState(
                            availableMetrics = data.map { metric ->
                                MetricDataUiItem(
                                    metricData = metric,
                                    isSelected = false
                                )
                            },
                            canProceed = false
                        )
                    )
                )
            }
        )
    }

    fun toggleMetric(metric: MetricDataUiItem) {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data

            if (currentData.isSheetLoading) {
                // prevent click continuously
                return@doOnSuccessState
            }

            val newItemState = metric.toggleSelectState()
            val newStateData = currentData.availableMetrics.toMutableList()
                .replaceBy(newItemState, condition = {
                    it == metric
                })


            updateState(
                BaseScreenState.Success(
                currentData.copy(
                    availableMetrics = newStateData,
                    showingDetailMetric = if (newItemState.isSelected) newItemState else null,
                    isSheetLoading = newItemState.isSelected,
                    canProceed = newStateData.any { it.isSelected }
                )
            ))
        }
    }

    fun onSheetShown() {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            updateState(
                BaseScreenState.Success(
                    currentData.copy(
                        isSheetLoading = false
                    )
                )
            )
        }
    }

    fun hideMetricDetailSheet() {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            updateState(
                BaseScreenState.Success(
                    currentData.copy(
                        showingDetailMetric = null,
                        isSheetLoading = false
                    )
                )
            )
        }
    }

    fun isSheetLoadingState(): Boolean {
        var result = false
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            result = currentData.isSheetLoading
        }
        return result
    }

    fun updateMetricDetail(newComingMetric: MetricData) {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            val newMetricItem = MetricDataUiItem(newComingMetric, true)
            val newStateData = currentData.availableMetrics.toMutableList()
                .replaceBy(newMetricItem, condition = {
                    it.metricData.type == newComingMetric.type
                })

            updateState(
                BaseScreenState.Success(
                    currentData.copy(
                        availableMetrics = newStateData,
                        showingDetailMetric = newMetricItem
                    )
                ))
        }
    }

    fun completeOnboarding() {
        appResultExecute(
            { onboardingUseCase(MetricData.getDefaultInitMetricsData()) },
            onSuccess = {
                onboardingStateFactory.setOnboarded(true)
            }
        )
    }
}