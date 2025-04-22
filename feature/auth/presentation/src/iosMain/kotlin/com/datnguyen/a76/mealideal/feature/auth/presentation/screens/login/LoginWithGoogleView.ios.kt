package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.resources.SharedRes

@Composable
actual fun LoginWithGoogleView(viewModel: AuthViewModel, onSignInDone: () -> Unit) {
    PrimaryButton(
        onClick = {

        },
        text = appString(SharedRes.strings.google_sign_in_button)
    )
}