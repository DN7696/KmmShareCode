package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.resources.SharedRes

@Composable
actual fun LoginWithGoogleView(viewModel: AuthViewModel, onSignInDone: () -> Unit) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    val googleSignInClient by lazy {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(AppPublicConfig.GOOGLE_SIGN_IN_CLIENT_ID)
            .requestEmail()
            .build()
        GoogleSignIn.getClient(context, gso)
    }

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                viewModel.signInWithGoogle(account.idToken, onSignInDone)
                println("Google Sign In Success: ${account.email}")
            } catch (e: ApiException) {
                println("Google Sign In Failed: ${e.message}")
            }
        } else {
            println("Google Sign In Cancelled ${result.data}")
        }
    }

    Column(
        modifier = Modifier.wrapContentSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PrimaryButton(
            onClick = {
                val signInIntent = googleSignInClient.signInIntent
                googleSignInLauncher.launch(signInIntent)
            },
            buttonContent = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = com.datnguyen.a76.mealideal.core.resources.R.drawable.car_black),
                        contentDescription = "Google"
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(appString(SharedRes.strings.google_sign_in_button))
                }
            }
        )
    }
}