package com.datnguyen.a76.mealideal.core.presentation.handlerdelegate

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState

interface StateUpdateHelper<T> {
    fun updateStateOnSuccess(transform: (T) -> T)
    fun updateStateOnSuccessOrElse(transform: (T) -> T, default: () -> T)
}

class StateUpdateHelperImpl<T>(
    private val stateManager: StateManager<T>
) : StateUpdateHelper<T> {

    override fun updateStateOnSuccess(transform: (T) -> T) {
        stateManager.state.value.doOnSuccessState { currentState ->
            val newData = transform(currentState.data)
            stateManager.updateSuccessData(newData)
        }
    }

    override fun updateStateOnSuccessOrElse(transform: (T) -> T, default: () -> T) {
        val currentState = stateManager.state.value
        if (currentState is BaseScreenState.Success) {
            val newData = transform(currentState.data)
            stateManager.updateSuccessData(newData)
        } else {
            stateManager.updateSuccessData(default())
        }
    }
}