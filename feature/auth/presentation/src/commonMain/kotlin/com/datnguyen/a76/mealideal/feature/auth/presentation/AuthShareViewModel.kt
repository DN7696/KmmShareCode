package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignUpWithEmailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthShareViewModel(
) : ViewModel() {

    init {
        print("zzzz AuthShareViewModel - init ${this} \n")
    }

    override fun onCleared() {
        print("zzzz AuthShareViewModel - Clear ${this} \n")
        super.onCleared()
    }
}