package com.datnguyen.a76.mealideal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(
    private val getAiKeyUseCase: IGetAiKeyUseCase
) : ViewModel() {
    private val _isLoadingInitApp = MutableStateFlow(false)
    val isLoadingInitApp = _isLoadingInitApp.asStateFlow()

    init {
//        viewModelScope.launch {
//            // Khởi tạo dữ liệu, load resources
//            delay(1000) // Thời gian splash tối thiểu
//            _isLoadingInitApp.value = false
//        }
    }
}