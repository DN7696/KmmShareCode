package com.datnguyen.a76.mealideal.core.presentation.screenbase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import kotlin.math.exp

abstract class BaseDetailViewModel<ScreenStateData : Any, DomainModel : Any>(
    viewModelHandler: ViewModelHandler<DetailScreenData<ScreenStateData>>
) : BaseViewModel<DetailScreenData<ScreenStateData>>(viewModelHandler) {

    protected var itemId: String? = null

    abstract suspend fun loadItem(id: String): AppResult<ScreenStateData>
    abstract suspend fun saveItem(item: ScreenStateData): AppResult<DomainModel>
    abstract suspend fun createItem(item: ScreenStateData): AppResult<DomainModel>
    abstract fun validateItem(item: ScreenStateData): Map<String, String>
    abstract fun createEmptyItem(): ScreenStateData

    fun initialize(id: String?, mode: DetailScreenMode = DetailScreenMode.View) {
        itemId = id

        when {
            id != null && mode != DetailScreenMode.Create -> {
                // Load existing item
                appResultExecute({
                    loadItem(id)
                }, onSuccess = { loadedItem ->
                    updateState(BaseScreenState.Success(
                        when (mode) {
                            DetailScreenMode.View -> DetailScreenData.ViewMode(loadedItem)
                            DetailScreenMode.Edit -> DetailScreenData.EditMode(
                                data = loadedItem,
                                originalData = loadedItem
                            )

                            else -> DetailScreenData.ViewMode(loadedItem)
                        }
                    ))
                })
            }

            mode == DetailScreenMode.Create -> {
                val emptyItem = createEmptyItem()
                updateState(
                    BaseScreenState.Success(
                        DetailScreenData.CreateMode(emptyItem)
                    )
                )
            }
        }
    }

    fun switchToEditMode() {
        state.value.doOnSuccessState { currentState ->
            when (val data = currentState.data) {
                is DetailScreenData.ViewMode -> {
                    updateState(
                        BaseScreenState.Success(
                            DetailScreenData.EditMode(
                                data = data.data,
                                originalData = data.data
                            )
                        )
                    )
                }

                else -> { /* Already in edit or create mode */
                }
            }
        }
    }

    fun cancelEdit() {
        state.value.doOnSuccessState { currentState ->
            when (val data = currentState.data) {
                is DetailScreenData.EditMode -> {
                    updateState(
                        BaseScreenState.Success(
                            DetailScreenData.ViewMode(data.originalData)
                        )
                    )
                }

                else -> { /* Not in edit mode */
                }
            }
        }
    }

    fun updateData(newData: ScreenStateData) {
        state.value.doOnSuccessState { currentState ->
            when (val data = currentState.data) {
                is DetailScreenData.EditMode -> {
                    val hasChanges = newData != data.originalData
                    updateState(
                        BaseScreenState.Success(
                            data.copy(
                                data = newData,
                                hasUnsavedChanges = hasChanges,
                                validationErrors = emptyMap()
                            )
                        )
                    )
                }

                is DetailScreenData.CreateMode -> {
                    updateState(
                        BaseScreenState.Success(
                            data.copy(
                                data = newData,
                                validationErrors = emptyMap()
                            )
                        )
                    )
                }

                else -> { /* Not in editable mode */
                }
            }
        }
    }

    fun save() {
        state.value.doOnSuccessState { currentState ->
            when (val data = currentState.data) {
                is DetailScreenData.EditMode -> {
                    // Validate
                    val errors = validateItem(data.data)
                    if (errors.isNotEmpty()) {
                        updateState(
                            BaseScreenState.Success(
                                data.copy(validationErrors = errors)
                            )
                        )
                        return@doOnSuccessState
                    }

                    // Save
                    appResultExecute(
                        { saveItem(data.data) },
                        onSuccess = { result ->
                            updateState(
                                BaseScreenState.Success(
                                    DetailScreenData.ViewMode(data.data)
                                )
                            )
                        }
                    )
                }

                is DetailScreenData.CreateMode -> {
                    // Validate
                    val errors = validateItem(data.data)
                    if (errors.isNotEmpty()) {
                        updateState(
                            BaseScreenState.Success(
                                data.copy(validationErrors = errors)
                            )
                        )
                        return@doOnSuccessState
                    }

                    // Create
                    appResultExecute(
                        { createItem(data.data) },
                        onSuccess = { result ->
                            // After successful creation, could navigate back

                            updateState(
                                BaseScreenState.Success(
                                    data.copy(validationErrors = emptyMap())
                                )
                            )
                        }
                    )
                }

                else -> { /* Not in saveable mode */
                }
            }
        }
    }
}