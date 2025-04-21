package com.datnguyen.a76.mealideal.core.navigation.state

interface INavigationAuthStateFactory {
    fun isAuthenticated(): Boolean
    fun setAuthenticated(authenticated: Boolean)
    fun observeAuthState(onChange: (Boolean) -> Unit)
}