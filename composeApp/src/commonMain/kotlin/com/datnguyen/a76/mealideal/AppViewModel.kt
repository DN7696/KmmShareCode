package com.datnguyen.a76.mealideal

import androidx.lifecycle.ViewModel
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase

class AppViewModel(
    private val getAiKeyUseCase: IGetAiKeyUseCase
) : ViewModel() {

}