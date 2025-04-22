package com.datnguyen.a76.mealideal.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.StringResource
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<T> : ViewModel() {

    private val _state = MutableStateFlow<BaseScreenState<T>>(BaseScreenState.Loading())
    val state: StateFlow<BaseScreenState<T>> = _state.asStateFlow()

    protected fun <R> appResultExecute(
        resultFunction: suspend () -> AppResult<R>,
        onSuccess: suspend (R) -> Unit,
        isShowLoading: Boolean = true
    ) {
        viewModelScope.launch {
            if (isShowLoading) _state.value = BaseScreenState.Loading()
            when (val result = resultFunction()) {
                is AppResult.Error -> {
                    _state.value = BaseScreenState.Error(getErrorMessage(result.errorEntity))
                }

                is AppResult.Success -> {
                    onSuccess(result.data)
                }

                else -> {

                }
            }
        }
    }

    protected fun <R> multipleAppResultsExecute(
        vararg results: suspend () -> AppResult<*>,
        transform: suspend (List<Any?>) -> R,
        onSuccess: suspend (R) -> Unit
    ) {
        viewModelScope.launch {

            _state.value = BaseScreenState.Loading()

            val deferredResults = results.map { async { it() } }
            val awaitedResults = deferredResults.awaitAll()

            when {
                awaitedResults.any { it is AppResult.Error } -> {
                    val error =
                        awaitedResults.first { it is AppResult.Error } as AppResult.Error
                    _state.value = BaseScreenState.Error(getErrorMessage(error.errorEntity))
                }

                else -> {
                    val successData = awaitedResults.map { (it as AppResult.Success<*>).data }
                    val transformedData = transform(successData)
                    onSuccess(transformedData)
                }
            }
        }
    }

    protected fun updateState(newState: BaseScreenState<T>) {
        _state.value = newState
    }

    private fun getErrorMessage(error: ErrorEntity?): StringResource {
        if (error == null) return SharedRes.strings.error_common

        return when (error) {
            is ErrorEntity.NetworkError -> SharedRes.strings.error_network
            is ErrorEntity.ServerError -> SharedRes.strings.error_server
            is ErrorEntity.AuthError -> SharedRes.strings.error_auth
            is ErrorEntity.NotFoundError -> SharedRes.strings.error_no_data
            is ErrorEntity.TimeoutError -> SharedRes.strings.error_timeout
            is ErrorEntity.CommonError -> {
                when (error.errorType) {
                    ErrorType.NETWORK -> SharedRes.strings.error_network
                    ErrorType.SERVER -> SharedRes.strings.error_server
                    ErrorType.AUTH -> SharedRes.strings.error_auth
                    ErrorType.TIMEOUT -> SharedRes.strings.error_timeout
                    else -> SharedRes.strings.error_common
                }
            }

            is ErrorEntity.DomainSpecificError -> when (error.domainErrorType) {
                DomainErrorType.InvalidInputError -> SharedRes.strings.error_input
                else -> SharedRes.strings.error_common
            }
        }
    }

}