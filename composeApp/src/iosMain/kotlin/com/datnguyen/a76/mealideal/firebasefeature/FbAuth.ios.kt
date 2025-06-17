package com.datnguyen.a76.mealideal.firebasefeature

import cocoapods.FirebaseAuth.FIRAuth
import cocoapods.FirebaseAuth.FIRAuthResultCallback
import com.datnguyen.a76.mealideal.composeappgateway.FbUser
import com.datnguyen.a76.mealideal.core.domain.model.User
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import platform.Foundation.NSError
import kotlin.coroutines.resume

@OptIn(ExperimentalForeignApi::class)
class FbIosAuth : FbAuth {

    private val auth: FIRAuth  by lazy {
        FIRAuth.auth()
    }

    override suspend fun signInWithEmail(email: String, password: String): Boolean {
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

    override suspend fun signUpWithEmail(email: String, password: String): Boolean {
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

    override suspend fun signOut() {
        try {
            auth.signOut(null)
        } catch (e: Exception) {
            println("❌ Sign out error: ${e.message}")
        }
    }

    override fun getCurrentUser(): FbUser? {
        return auth.currentUser()?.let { firebaseUser ->
            FbUser(
                uid = firebaseUser.uid(),
                email = firebaseUser.email(),
                displayName = firebaseUser.displayName(),
                photoUrl = firebaseUser.photoURL()?.toString()
            )
        }
    }

    override suspend fun sendPasswordReset(email: String) {
    }

    override suspend fun signInWithGoogle(googleIdToken: String): FbUser {
        return FbUser(
            "", "", "", ""
        )
//        return try {
//            // 1. Configure Google Sign In
//            GIDS.sharedInstance.configuration = GIDConfiguration(
//                clientID: FIRApp.defaultApp()?.options?.clientID ?? ""
//            )
//
//            // 2. Start Google Sign In flow
//            val result = GIDSignIn.sharedInstance.signInWithPresenting(
//                UIApplication.shared.windows.first?.rootViewController
//            )
//
//            // 3. Get Firebase credential
//            guard let idToken = result.user.idToken?.tokenString else {
//                throw Exception("No ID token")
//            }
//
//            let credential = FIRGoogleAuthProvider.credential(
//                    withIDToken: idToken,
//            accessToken: result.user.accessToken.tokenString
//            )
//
//            // 4. Sign in with Firebase
//            let authResult = try await auth.signIn(with: credential)
//
//                // 5. Create AuthUser
//                Result.success(
//                    AuthUser(
//                        id = authResult.user.uid,
//                        name = authResult.user.displayName,
//                        email = authResult.user.email,
//                        photoUrl = authResult.user.photoURL?.absoluteString,
//                        provider = "google"
//                    )
//                )
//            } catch (e: Exception) {
//            Result.failure(e)
//        }
    }
}