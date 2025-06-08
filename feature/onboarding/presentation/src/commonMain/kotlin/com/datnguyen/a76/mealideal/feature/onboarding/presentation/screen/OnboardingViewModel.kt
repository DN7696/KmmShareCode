package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen

import com.datnguyen.a76.mealideal.core.domain.extensions.replaceBy
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetInitialMetricsUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsStringUtilUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IOnboardingUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.model.MetricDataUiItem
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.state.OnboardingSuccessDataState

class OnboardingViewModel(
    viewModelHandler: ViewModelHandler<OnboardingSuccessDataState>,
    private val onboardingUseCase: IOnboardingUseCase,
    private val getInitialMetricsUseCase: IGetInitialMetricsUseCase,
    private val getMetricsStringUtilUseCase: IGetMetricsStringUtilUseCase,
) : BaseViewModel<OnboardingSuccessDataState>(viewModelHandler) {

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

    fun getTextDisplayForObject(objectInput: Any): String {
        return getMetricsStringUtilUseCase(objectInput)
    }

    fun toggleMetric(metric: MetricDataUiItem) {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data

            if (currentData.isSheetLoading) {
                // prevent click continuously
                return@doOnSuccessState
            }

            val newStateData = currentData.availableMetrics.toMutableList()
                .replaceBy(metric, condition = {
                    it.metricData.type == metric.metricData.type
                })

            updateState(
                BaseScreenState.Success(
                    currentData.copy(
                        availableMetrics = newStateData,
                        showingDetailMetric = metric,
                        isSheetLoading = true,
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

    fun resetAndUnselectedThisMetrics(metric: MetricDataUiItem) {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            val newItemState = metric.unselectThisItem()
            val newStateData = currentData.availableMetrics.toMutableList()
                .replaceBy(newItemState, condition = {
                    it.metricData.type == metric.metricData.type
                })

            updateState(
                BaseScreenState.Success(
                    currentData.copy(
                        availableMetrics = newStateData,
                        showingDetailMetric = null,
                        isSheetLoading = false,
                        canProceed = newStateData.any { it.isSelected }
                    )
                ))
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
            val newMetricItem =
                MetricDataUiItem(newComingMetric, newComingMetric.isMetricHasSetting())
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
                )
            )
        }
    }

    fun completeOnboarding(currentCountry: String) {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            val currentMetricSetting = currentData.availableMetrics.map { it.metricData }.filter {
                it.isMetricHasSetting()
            }
            appResultExecute(
                { onboardingUseCase(currentMetricSetting, currentCountry)
                },
                onSuccess = {
                    updateState(BaseScreenState.Success(
                        currentData.copy(
                            isPassOnBoarding = true
                        )
                    ))
                }
            )
        }
    }
}