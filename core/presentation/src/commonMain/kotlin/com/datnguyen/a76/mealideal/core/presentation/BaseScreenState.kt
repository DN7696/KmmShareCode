package com.datnguyen.a76.mealideal.core.presentation

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState.Success
import dev.icerock.moko.resources.StringResource

sealed class BaseScreenState<T> {
    class Loading<T> : BaseScreenState<T>()
    data class Success<T>(val data: T) : BaseScreenState<T>()
    data class Error<T>(val messageErrorResId: StringResource) : BaseScreenState<T>()
}

fun <T> BaseScreenState<T>.doOnSuccessState(action: (Success<T>) -> Unit): BaseScreenState<T> {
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