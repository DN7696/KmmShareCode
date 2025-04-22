package com.datnguyen.a76.mealideal.feature.main.setting.presentation.screens

import com.datnguyen.a76.mealideal.core.domain.extensions.replaceBy
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IGetAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase.IUpdateAppSettingUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.state.SettingSuccessDataState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SettingViewModel(
    private val getAppSettingUseCase: IGetAppSettingUseCase,
    private val updateAppSettingUseCase: IUpdateAppSettingUseCase
) : BaseViewModel<SettingSuccessDataState>() {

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
                            appSettings = data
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
}