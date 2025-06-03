package com.datnguyen.a76.mealideal.core.presentation.handlerdelegate

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch

interface AppResultExecutor<T> {
    var coroutineScope: CoroutineScope?

    fun setExecutionCoroutineScope(executeScope: CoroutineScope)

    fun <R> appResultExecute(
        resultFunction: suspend () -> AppResult<R>,
        onSuccess: suspend (R) -> Unit,
        isShowLoading: Boolean = true
    )

    fun <R> multipleAppResultsExecute(
        vararg results: suspend () -> AppResult<*>,
        transform: suspend (List<Any?>) -> R,
        onSuccess: suspend (R) -> Unit
    )
}

class AppResultExecutorImpl<T>(
    private val stateManager: StateManager<T>,
    private val errorMessageHandler: ErrorMessageHandler,
) : AppResultExecutor<T> {
    override var coroutineScope: CoroutineScope? = null

    override fun setExecutionCoroutineScope(executeScope: CoroutineScope) {
        this.coroutineScope = executeScope
    }

    override fun <R> appResultExecute(
        resultFunction: suspend () -> AppResult<R>,
        onSuccess: suspend (R) -> Unit,
        isShowLoading: Boolean
    ) {
        coroutineScope?.launch {
            if (isShowLoading) stateManager.showLoading()

            when (val result = resultFunction()) {
                is AppResult.Error -> {
                    stateManager.showError(errorMessageHandler.getErrorMessage(result.errorEntity))
                }
                is AppResult.Success -> {
                    onSuccess(result.data)
                }
                else -> {
                    // Handle other cases if needed
                }
            }
        }
    }

    override fun <R> multipleAppResultsExecute(
        vararg results: suspend () -> AppResult<*>,
        transform: suspend (List<Any?>) -> R,
        onSuccess: suspend (R) -> Unit
    ) {
        coroutineScope?.launch {
            stateManager.showLoading()

            val deferredResults = results.map { async { it() } }
            val awaitedResults = deferredResults.awaitAll()

            when {
                awaitedResults.any { it is AppResult.Error } -> {
                    val error = awaitedResults.first { it is AppResult.Error } as AppResult.Error
                    stateManager.showError(errorMessageHandler.getErrorMessage(error.errorEntity))
                }
                else -> {
                    val successData = awaitedResults.map { (it as AppResult.Success<*>).data }
                    val transformedData = transform(successData)
                    onSuccess(transformedData)
                }
            }
        }
    }
}