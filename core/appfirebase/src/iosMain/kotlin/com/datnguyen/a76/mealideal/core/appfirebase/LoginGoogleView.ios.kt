package com.datnguyen.a76.mealideal.core.appfirebase

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.Text
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.Z
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import cocoapods.GoogleSignIn.GIDSignIn
import cocoapods.GoogleSignIn.GIDConfiguration
import com.datnguyen.a76.mealideal.composeappgateway.LoginWithGoogleViewGateway
import kotlinx.cinterop.ExperimentalForeignApi
import platform.UIKit.UIApplication
import kotlinx.coroutines.launch

actual class LoginGoogleView {
    @Composable
    actual fun LoginGoogleView(onLoginGoogle: (String?) -> Unit) {
//        val coroutineScope = rememberCoroutineScope()
//
//        // Configure Google Sign-In
//        val gidSignIn by lazy {
//            GIDConfiguration.alloc()
//            val configuration = GIDConfiguration(AppPublicConfig.GOOGLE_SIGN_IN_CLIENT_ID)
//            GIDSignIn.sharedInstance.setConfiguration(configuration)
//            GIDSignIn.sharedInstance
//        }
//
//        PrimaryButton(
//            onClick = {
////                coroutineScope.launch {
////                    try {
////                        // Get the root view controller
////                        val rootViewController = UIApplication.sharedApplication.keyWindow?.rootViewController
////
////                        if (rootViewController != null) {
////                            // Sign in with Google
////                            gidSignIn.signInWithPresentingViewController(rootViewController) { gidSignInResult, nsError ->
////                                nsError?.let {
////                                    println("❌ Google Sign-In error: ${nsError.localizedDescription}")
////                                    return@signInWithPresentingViewController
////                                }
////
////                                val idToken = gidSignInResult?.user?.idToken?.tokenString
////                                if (idToken != null) {
////                                    // Call viewModel with the ID token (similar to Android)
////                                    onLoginGoogle(idToken)
////                                } else {
////                                    println("❌ Failed to get ID token from Google Sign-In")
////                                }
////                            }
////                        } else {
////                            println("❌ Root view controller is null")
////                        }
////                    } catch (e: Exception) {
////                        println("❌ Google Sign-In exception: ${e.message}")
////                    }
////                }
//            },
//            buttonContent = {
//                Row(
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
////                    Image(
////                        painter = painterResource(id = com.datnguyen.a76.mealideal.core.resources.R.drawable.car_black),
////                        contentDescription = "Google"
////                    )
//                    Spacer(modifier = Modifier.width(8.dp))
//                    Text(appString(SharedRes.strings.google_sign_in_button))
//                }
//            }
//        )
    }
}