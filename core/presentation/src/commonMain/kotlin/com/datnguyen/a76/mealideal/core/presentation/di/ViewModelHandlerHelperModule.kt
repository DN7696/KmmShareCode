package com.datnguyen.a76.mealideal.core.presentation.di

import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.AppResultExecutor
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.AppResultExecutorImpl
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.ErrorMessageHandler
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.ErrorMessageHandlerImpl
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.StateManager
import com.datnguyen.a76.mealideal.core.presentation.handlerdelegate.StateManagerImpl
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandlerImpl
import org.koin.core.module.Module
import org.koin.dsl.module

val coreViewModelModule = module {
    factory<ErrorMessageHandler> { ErrorMessageHandlerImpl() }
}

inline fun <reified T> Module.viewModelHandler() {
    factory<StateManager<T>> { StateManagerImpl() }
    factory<AppResultExecutor<T>> {
        AppResultExecutorImpl(get<StateManager<T>>(), get<ErrorMessageHandler>())
    }
    factory<ViewModelHandler<T>> {
        ViewModelHandlerImpl(
            stateManager = get<StateManager<T>>(),
            appResultExecutor = get<AppResultExecutor<T>>()
        )
    }
}