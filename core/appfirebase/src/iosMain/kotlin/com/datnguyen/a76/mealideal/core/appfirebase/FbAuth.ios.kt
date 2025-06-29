package com.datnguyen.a76.mealideal.core.appfirebase

import cocoapods.FirebaseAuth.FIRAuth
import cocoapods.FirebaseAuth.FIRAuthResultCallback
import cocoapods.FirebaseAuth.FIRGoogleAuthProvider
import com.datnguyen.a76.mealideal.composeappgateway.FbUser
import com.datnguyen.a76.mealideal.core.domain.model.User
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import platform.Foundation.NSError
import kotlin.coroutines.resume
import cocoapods.GoogleSignIn.GIDSignIn
import kotlin.coroutines.suspendCoroutine
import platform.UIKit.UIApplication

@OptIn(ExperimentalForeignApi::class)
actual class FbAuth {

    private val auth: FIRAuth  by lazy {
        FIRAuth.auth()
    }

    actual suspend fun signInWithEmail(email: String, password: String): Boolean {
        return withContext(Dispatchers.IO) {
            suspendCancellableCoroutine { continuation ->

                auth.signInWithEmail(email = email, password = password) { authResult, error ->
                    println("AUTH --- ${authResult} -- ${error}")
                    if (error == null) {
                        continuation.resume(
                            true
                        )
                    } else {
                        continuation.resume(
                            false
                        )
                    }
                }
            }
        }
    }

    actual suspend fun signUpWithEmail(email: String, password: String): Boolean {
        return withContext(Dispatchers.IO) {
            suspendCancellableCoroutine { continuation ->

                auth.createUserWithEmail(email = email, password = password) { authResult, error ->

                    if (error == null && authResult?.user() != null) {
                        continuation.resume(true)
                    } else {
                        continuation.resume(false)
                    }
                }
            }
        }
    }

    actual suspend fun signOut() {
        try {
            auth.signOut(null)
        } catch (e: Exception) {
            println("❌ Sign out error: ${e.message}")
        }
    }

    actual fun getCurrentUser(): com.datnguyen.a76.mealideal.composeappgateway.FbUser? {
        return auth.currentUser()?.let { firebaseUser ->
            FbUser(
                uid = firebaseUser.uid(),
                email = firebaseUser.email(),
                displayName = firebaseUser.displayName(),
                photoUrl = firebaseUser.photoURL()?.toString()
            )
        }
    }

    actual suspend fun sendPasswordReset(email: String) {
    }

    actual suspend fun signInWithGoogle(googleIdToken: String): com.datnguyen.a76.mealideal.composeappgateway.FbUser {
        return signInWithGoogle(googleIdToken, "")
    }

    suspend fun signInWithGoogle(googleIdToken: String, accessToken: String): com.datnguyen.a76.mealideal.composeappgateway.FbUser {
        return withContext(Dispatchers.IO) {
            suspendCancellableCoroutine { continuation ->

                // Create Firebase credential using Google ID token and access token
                val credential = FIRGoogleAuthProvider.credentialWithIDToken(
                    idToken = googleIdToken,
                    accessToken = accessToken
                )

                // Sign in with Firebase using the credential
                auth.signInWithCredential(credential) { authResult, error ->
                    if (error == null && authResult?.user() != null) {
                        val user = authResult.user()
                        val fbUser = FbUser(
                            uid = user.uid(),
                            email = user.email(),
                            displayName = user.displayName(),
                            photoUrl = user.photoURL()?.toString()
                        )
                        continuation.resume(fbUser)
                    } else {
                        println("❌ Firebase Google Sign-In error: ${error?.localizedDescription}")
                        // Return empty user on error
                        continuation.resume(FbUser("", "", "", ""))
                    }
                }
            }
        }
    }
}