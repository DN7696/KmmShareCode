package com.datnguyen.a76.mealideal.core.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

abstract class BaseViewModel<T>(
    private val viewModelHandler: ViewModelHandler<T>
) : ViewModel(), ViewModelHandler<T> by viewModelHandler {

    init {
        viewModelHandler.setExecutionCoroutineScope(viewModelScope)
    }
}

