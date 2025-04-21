package com.datnguyen.a76.mealideal.feature.auth.presentation

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationAuthStateFactory
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase

class NavigationAuthStateFactory(
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
) : INavigationAuthStateFactory {

    private var isAuthenticated: Boolean
    private val observers = mutableListOf<(Boolean) -> Unit>()

    init {
        val userRes = getCurrentUserUseCase()
        isAuthenticated = userRes is AppResult.Success && userRes.data != null
    }

    override fun isAuthenticated(): Boolean {
        return isAuthenticated
    }

    override fun setAuthenticated(authenticated: Boolean) {
        isAuthenticated = authenticated
        observers.forEach { it(authenticated) }
    }

    override fun observeAuthState(onChange: (Boolean) -> Unit) {
        observers.add(onChange)
        onChange(isAuthenticated)
    }

}