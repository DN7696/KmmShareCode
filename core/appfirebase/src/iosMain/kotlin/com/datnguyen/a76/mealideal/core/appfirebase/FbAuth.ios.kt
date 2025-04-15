package com.datnguyen.a76.mealideal.core.appfirebase

class FbIosAuth: FbAuth {
    override suspend fun signInWithEmail(email: String, password: String): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun signUpWithEmail(email: String, password: String): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun signOut() {
        TODO("Not yet implemented")
    }

    override fun getCurrentUser(): FbUser? {
        TODO("Not yet implemented")
    }

    override suspend fun sendPasswordReset(email: String) {
        TODO("Not yet implemented")
    }

    override suspend fun signInWithGoogle(googleIdToken: String): FbUser {
        TODO("Not yet implemented")
//        return try {
//            // 1. Configure Google Sign In
//            GIDSignIn.sharedInstance.configuration = GIDConfiguration(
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