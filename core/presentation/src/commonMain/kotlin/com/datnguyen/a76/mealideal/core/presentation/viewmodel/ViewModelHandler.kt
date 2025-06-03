package com.datnguyen.a76.mealideal.core.presentation.viewmodel

import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.AppResultExecutor
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.StateManager

interface ViewModelHandler<T> : StateManager<T>, AppResultExecutor<T>

class ViewModelHandlerImpl<T>(
    stateManager: StateManager<T>,
    appResultExecutor: AppResultExecutor<T>
) : ViewModelHandler<T>,
    StateManager<T> by stateManager,
    AppResultExecutor<T> by appResultExecutor
