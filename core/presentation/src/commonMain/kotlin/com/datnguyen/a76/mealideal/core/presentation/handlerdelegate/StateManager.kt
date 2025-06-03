package com.datnguyen.a76.mealideal.core.presentation.handlerdelegate

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import dev.icerock.moko.resources.StringResource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface StateManager<T> {
    val state: StateFlow<BaseScreenState<T>>
    fun updateState(newState: BaseScreenState<T>)
    fun updateSuccessData(data: T)
    fun showLoading(message: StringResource? = null)
    fun showError(message: StringResource)
}

class StateManagerImpl<T> : StateManager<T> {
    private val _state = MutableStateFlow<BaseScreenState<T>>(BaseScreenState.Loading())
    override val state: StateFlow<BaseScreenState<T>> = _state.asStateFlow()

    override fun updateState(newState: BaseScreenState<T>) {
        _state.value = newState
    }

    override fun updateSuccessData(data: T) {
        _state.value = BaseScreenState.Success(data)
    }

    override fun showLoading(message: StringResource?) {
        _state.value = BaseScreenState.Loading(message)
    }

    override fun showError(message: StringResource) {
        _state.value = BaseScreenState.Error(message)
    }
}