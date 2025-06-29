package com.datnguyen.a76.mealideal.core.appfirebase

import androidx.compose.runtime.Composable

expect class LoginGoogleView {
    @Composable
    fun LoginGoogleView(onLoginGoogle: (String?) -> Unit)
}