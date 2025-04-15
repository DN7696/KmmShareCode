package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignOutUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignUpWithEmailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val signInWithEmailUseCase: ISignInWithEmailUseCase,
    private val signUpWithEmailUseCase: ISignUpWithEmailUseCase,
    private val signOutUseCase: ISignOutUseCase,
    private val sendPasswordResetUseCase: ISendPasswordResetUseCase,
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
    private val singInWithGoogleUseCase: ISignInWithGoogleUseCase
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            val result = signInWithEmailUseCase(email, password)
            result.handleResult(
                onSuccess = { data ->
                    data?.let {
                        _user.value = data
                        _authState.value = AuthState.Success(data)
                    }
                },
                onError = { error ->
                    _authState.value = AuthState.Error("Sign in failed")
                },
                onLoading = {
                    _authState.value = AuthState.Loading
                }
            )
        }
    }

    fun signOut() {

    }

    fun signInWithGoogle(googleIdToken: String?, onSignInDone: () -> Unit) {
        viewModelScope.launch {
            val result = singInWithGoogleUseCase.invoke(googleIdToken)
            result.handleResult(
                onSuccess = { data ->
                    onSignInDone.invoke()
                },
                onError = { error ->
                },
                onLoading = {
                }
            )
        }
    }

}