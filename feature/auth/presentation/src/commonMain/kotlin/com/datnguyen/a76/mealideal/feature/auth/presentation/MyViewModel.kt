package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.presentation.UiState
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.core.presentation.toUiState
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MyViewModel(
    private val loginFlowUseCase: ILoginFlowUseCase,
    private val loginSuspendUseCase: ILoginSuspendUseCase
) : ViewModel() {

    private val _suspendState = mutableStateOf(UiState<String>())
    val suspendState: State<UiState<String>> = _suspendState

    // Flow collection state
    private val _loginFlow = loginFlowUseCase().toUiState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UiState(isLoading = true)
        )
    val loginFlow = _loginFlow

    init {
//        loginSuspend()
    }

    fun loginSuspend() {
        _suspendState.value = UiState(isLoading = true)

        viewModelScope.launch {
            val result = loginSuspendUseCase()
            result.handleResult(
                onSuccess = { data ->
                    _suspendState.value = UiState(data = data)
                },
                onError = { error ->
                    _suspendState.value = UiState(error = error)
                },
                onLoading = {
                    _suspendState.value = UiState(isLoading = true)
                }
            )
        }
    }

}