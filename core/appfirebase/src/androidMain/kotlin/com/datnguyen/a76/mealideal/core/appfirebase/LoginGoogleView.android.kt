package com.datnguyen.a76.mealideal.core.appfirebase

import androidx.compose.runtime.Composable
import android.annotation.SuppressLint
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.resources.R
import com.datnguyen.a76.mealideal.core.resources.SharedRes

actual class LoginGoogleView {

    @Composable
    actual fun LoginGoogleView(onLoginGoogle: (String?) -> Unit) {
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
                    onLoginGoogle(account.idToken)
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
                            painter = painterResource(id = R.drawable.car_black),
                            contentDescription = "Google"
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(appString(SharedRes.strings.google_sign_in_button))
                    }
                }
            )
        }
    }
}