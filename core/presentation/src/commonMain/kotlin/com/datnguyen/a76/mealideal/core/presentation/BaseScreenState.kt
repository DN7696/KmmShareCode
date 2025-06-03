package com.datnguyen.a76.mealideal.core.presentation

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState.Success
import dev.icerock.moko.resources.StringResource

sealed class BaseScreenState<out T> {
    data class Loading(val message: StringResource? = null) : BaseScreenState<Nothing>()
    data class Success<T>(val data: T) : BaseScreenState<T>()
    data class Error(val messageErrorResId: StringResource) : BaseScreenState<Nothing>()

    val isLoading: Boolean get() = this is Loading
    val isSuccess: Boolean get() = this is Success
    val isError: Boolean get() = this is Error
}

inline fun <T> BaseScreenState<T>.doOnSuccessState(action: (Success<T>) -> Unit): BaseScreenState<T> {
    if (this is Success) {
        action(this)
    }
    return this
}

suspend fun <T> BaseScreenState<T>.doOnSuccessStateSuspend(action: suspend (Success<T>) -> Unit): BaseScreenState<T> {
    if (this is Success) {
        action(this)
    }
    return this
}

inline fun <T> BaseScreenState<T>.doOnLoadingState(action: (BaseScreenState.Loading) -> Unit) {
    if (this is BaseScreenState.Loading) {
        action(this)
    }
}

inline fun <T> BaseScreenState<T>.doOnErrorState(action: (BaseScreenState.Error) -> Unit) {
    if (this is BaseScreenState.Error) {
        action(this)
    }
}