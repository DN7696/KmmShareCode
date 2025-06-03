package com.datnguyen.a76.mealideal.core.presentation.screenbase

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState

val <T> DetailScreenState<T>.mode: DetailScreenMode
    get() = (this as? BaseScreenState.Success)?.data?.mode ?: DetailScreenMode.View

val <T> DetailScreenState<T>.currentData: T?
    get() = (this as? BaseScreenState.Success)?.data?.data

val <T> DetailScreenState<T>.hasUnsavedChanges: Boolean
    get() = (this as? BaseScreenState.Success)?.data?.let { data ->
        when (data) {
            is DetailScreenData.EditMode -> data.hasUnsavedChanges
            else -> false
        }
    } ?: false

val <T> DetailScreenState<T>.validationErrors: Map<String, String>
    get() = (this as? BaseScreenState.Success)?.data?.let { data ->
        when (data) {
            is DetailScreenData.EditMode -> data.validationErrors
            is DetailScreenData.CreateMode -> data.validationErrors
            else -> emptyMap()
        }
    } ?: emptyMap()

val <T> DetailScreenState<T>.originalData: T?
    get() = (this as? BaseScreenState.Success)?.data?.let { data ->
        when (data) {
            is DetailScreenData.EditMode -> data.originalData
            else -> null
        }
    }