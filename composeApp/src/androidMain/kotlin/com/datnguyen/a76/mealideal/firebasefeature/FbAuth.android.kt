package com.datnguyen.a76.mealideal.firebasefeature

import com.datnguyen.a76.mealideal.composeappgateway.FbUser
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.tasks.await

class AndroidFbAuth : FbAuth {
    private val auth = Firebase.auth


    /**
     * Login with google -> tokenId -> using Firebase to create acc base on google id
     */
    override suspend fun signInWithGoogle(googleIdToken: String): FbUser {

        // Get Firebase credential
        val credential = GoogleAuthProvider.getCredential(googleIdToken, null)

        // Sign in with Firebase
        val authResult = auth.signInWithCredential(credential).await()

        // 5. Create AuthUser
        val user = authResult.user
        return FbUser(
            uid = user?.uid ?: "",
            displayName = user?.displayName,
            email = user?.email,
            photoUrl = user?.photoUrl?.toString(),
        )
    }

    override suspend fun signInWithEmail(email: String, password: String): Boolean {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun signUpWithEmail(email: String, password: String): Boolean {
        return try {
            auth.createUserWithEmailAndPassword(email, password).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun signOut() {
        try {
            auth.signOut()
        } catch (e: Exception) {
            println("❌ Sign out error: ${e.message}")
        }
    }

    override fun getCurrentUser(): FbUser? {
        return auth.currentUser?.let { firebaseUser ->
            FbUser(
                uid = firebaseUser.uid,
                email = firebaseUser.email,
                displayName = firebaseUser.displayName,
                photoUrl = firebaseUser.photoUrl?.toString()
            )
        }
    }

    override suspend fun sendPasswordReset(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }
}