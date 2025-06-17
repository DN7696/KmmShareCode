package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILogoutUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignUpWithEmailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val signInWithEmailUseCase: ISignInWithEmailUseCase,
    private val signUpWithEmailUseCase: ISignUpWithEmailUseCase,
    private val sendPasswordResetUseCase: ISendPasswordResetUseCase,
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
    private val singInWithGoogleUseCase: ISignInWithGoogleUseCase,
    private val logoutUseCase: ILogoutUseCase,
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        viewModelScope.launch {
            getCurrentUserUseCase().handleResult(
                onSuccess = { user ->
                    _user.value = user
                }
            )
        }
    }
    
    fun resetState() {
        _user.value = null
        _authState.value = AuthState.Initial
        checkCurrentUser()
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            signInWithEmailUseCase(email, password).handleResult(
                onSuccess = { user ->
                    user?.let {
                        _user.value = user
                        _authState.value = AuthState.Success(user)
                    }
                },
                onError = { error ->
                    _authState.value = AuthState.Error(error)
                }
            )
        }
    }

    fun signInWithGoogle(googleIdToken: String?) {
        viewModelScope.launch {
            val result = singInWithGoogleUseCase.invoke(googleIdToken)
            result.handleResult(
                onSuccess = { data ->
                    checkCurrentUser()
                }
            )
        }
    }

    fun signUp(email: String, passWord: String, displayName: String) {
        viewModelScope.launch {
            val result = signUpWithEmailUseCase.invoke(email, passWord)
            result.handleResult(
                onSuccess = { data ->
                    checkCurrentUser()
                }
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            val result = logoutUseCase.invoke()
            result.handleResult(
                onSuccess = { data ->
                    checkCurrentUser()
                }
            )
        }
    }
}