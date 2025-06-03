package com.datnguyen.a76.mealideal.core.presentation.screenbase

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState

typealias DetailScreenState<T> = BaseScreenState<DetailScreenData<T>>

sealed class DetailScreenData<T> {
    abstract val mode: DetailScreenMode
    abstract val data: T?

    data class ViewMode<T>(
        override val data: T
    ) : DetailScreenData<T>() {
        override val mode = DetailScreenMode.View
    }

    data class EditMode<T>(
        override val data: T,
        val originalData: T,
        val hasUnsavedChanges: Boolean = false,
        val validationErrors: Map<String, String> = emptyMap()
    ) : DetailScreenData<T>() {
        override val mode = DetailScreenMode.Edit
    }

    data class CreateMode<T>(
        override val data: T,
        val validationErrors: Map<String, String> = emptyMap()
    ) : DetailScreenData<T>() {
        override val mode = DetailScreenMode.Create
    }
}