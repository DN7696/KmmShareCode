package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel

@Composable
actual fun LoginWithGoogleView(viewModel: AuthViewModel, onSignInDone: () -> Unit) {
    Button(
        onClick = {

        }
    ) {
        Text("Sign in with Google")
    }
}