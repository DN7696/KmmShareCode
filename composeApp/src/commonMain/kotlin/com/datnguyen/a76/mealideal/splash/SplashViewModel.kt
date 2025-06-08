package com.datnguyen.a76.mealideal.splash

import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.ICheckOnboardedUseCase

class SplashViewModel(
    viewModelHandler: ViewModelHandler<SplashScreenState>,
    private val getAiKeyUseCase: IGetAiKeyUseCase,
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
    private val checkOnboardedUseCase: ICheckOnboardedUseCase
) : BaseViewModel<SplashScreenState>(viewModelHandler) {

    fun checkAppState() {
        multipleAppResultsExecute(
            { getCurrentUserUseCase() },
            { checkOnboardedUseCase() },
            transform = {
                val isLoggedIn = (it.getOrNull(0) as? User) != null
                val isPassOnboarding = (it.getOrNull(1) as? Boolean) == true
                Pair(isLoggedIn, isPassOnboarding)
            },
            onSuccess = {
                updateState(
                    BaseScreenState.Success(
                        SplashScreenState(
                            isLoggedIn = it.first,
                            isPassOnboarding = it.second
                        )
                    )
                )
            }
        )
    }

    init {
//        viewModelScope.launch {
//            // Khởi tạo dữ liệu, load resources
//            delay(1000) // Thời gian splash tối thiểu
//            _isLoadingInitApp.value = false
//        }
    }
}