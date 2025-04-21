package com.datnguyen.a76.mealideal.core.presentation

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class UiState<T>(
    val isLoading: Boolean = false,
    val data: T? = null,
    val error: ErrorEntity? = null
)

suspend fun <T> AppResult<T>.handleResult(
    onSuccess: suspend (T) -> Unit,
    onError: suspend (ErrorEntity) -> Unit = {},
    onLoading: suspend () -> Unit = {}
) {
    when (this) {
        is AppResult.Success -> onSuccess(data)
        is AppResult.Error -> onError(errorEntity)
        is AppResult.Loading -> onLoading()
    }
}

fun <T> Flow<AppResult<T>>.toUiState(): Flow<UiState<T>> {
    return map { result ->
        when (result) {
            is AppResult.Success -> UiState(data = result.data)
            is AppResult.Error -> UiState(error = result.errorEntity)
            is AppResult.Loading -> UiState(isLoading = true)
        }
    }
}
