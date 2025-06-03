package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.IGetMealRecommendationUseCase

class HomeViewModel(
    viewModelHandler: ViewModelHandler<HomeScreenSuccessDataState>,
    private val getMealRecommendationUseCase: IGetMealRecommendationUseCase
) : BaseViewModel<HomeScreenSuccessDataState>(viewModelHandler) {

    init {
        loadInitialState()
    }

    fun loadInitialState() {
        appResultExecute(
            { getMealRecommendationUseCase() },
            onSuccess = { data ->
                updateState(
                    BaseScreenState.Success(
                        HomeScreenSuccessDataState(
                            meal = data?.meal
                        )
                    )
                )
            }
        )
    }
} 