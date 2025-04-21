package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationAuthStateFactory
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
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
    private val singInWithGoogleUseCase: ISignInWithGoogleUseCase,
    private val authStateFactory: INavigationAuthStateFactory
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
                    if (user != null) {
                        authStateFactory.setAuthenticated(true)
                    }
                }
            )
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            signInWithEmailUseCase(email, password).handleResult(
                onSuccess = { user ->
                    user?.let {
                        _user.value = user
                        _authState.value = AuthState.Success(user)
                        authStateFactory.setAuthenticated(true)
                    }
                },
                onError = { error ->
                    _authState.value = AuthState.Error(error)
                }
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            signOutUseCase().handleResult(
                onSuccess = {
                    _user.value = null
                    _authState.value = AuthState.Initial
                    authStateFactory.setAuthenticated(false)
                }
            )
        }
    }

    fun signInWithGoogle(googleIdToken: String?, onSignInDone: () -> Unit) {
        viewModelScope.launch {
            val result = singInWithGoogleUseCase.invoke(googleIdToken)
            result.handleResult(
                onSuccess = { data ->
                    onSignInDone.invoke()
                    checkCurrentUser()
                }
            )
        }
    }

}