package com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens

import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IGetAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.ISignOutUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IUpdateAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.state.SettingSuccessDataState

class SettingViewModel(
    viewModelHandler: ViewModelHandler<SettingSuccessDataState>,
    private val getAppSettingUseCase: IGetAppSettingUseCase,
    private val updateAppSettingUseCase: IUpdateAppSettingUseCase,
    private val signOutUseCase: ISignOutUseCase,
) : BaseViewModel<SettingSuccessDataState>(viewModelHandler) {

    init {
        loadInitialState()
    }

    fun loadInitialState() {
        appResultExecute(
            { getAppSettingUseCase() },
            onSuccess = { data ->
                updateState(
                    BaseScreenState.Success(
                        SettingSuccessDataState(
                            appSettings = data,
                            showMenu = false
                        )
                    )
                )
            }
        )
    }

    fun updateThemeMode(appThemeSetting: AppThemeSetting) {
        val currentSetting = (state.value as? BaseScreenState.Success)?.data ?: return
        appResultExecute(
            { updateAppSettingUseCase.invoke(appThemeSetting, null, null) },
            onSuccess = {
                val newStateData = currentSetting.copy(appSettings = currentSetting.appSettings.copy(theme = appThemeSetting))
                updateState(BaseScreenState.Success(newStateData))
            }
        )
    }
    
    fun toggleMenu() {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            updateState(currentState.copy(data = currentData.copy(showMenu = !currentData.showMenu)))
        }
    }
    
    fun hideMenu() {
        state.value.doOnSuccessState { currentState ->
            val currentData = currentState.data
            if (currentData.showMenu) {
                updateState(currentState.copy(data = currentData.copy(showMenu = false)))
            }
        }
    }
    
    fun logout() {
        hideMenu()
        appResultExecute(
            { signOutUseCase() },
            onSuccess = {
                state.value.doOnSuccessState { currentState ->
                    val currentData = currentState.data
                    updateState(currentState.copy(data = currentData.copy(isLoggedOut = true)))
                }
            }
        )
    }
}