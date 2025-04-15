package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel

@Composable
expect fun LoginWithGoogleView(viewModel: AuthViewModel, onSignInDone: () -> Unit)