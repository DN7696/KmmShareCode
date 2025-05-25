package com.datnguyen.a76.mealideal.composeappgateway

interface FbAuthGateway {
    suspend fun signInWithGoogle(googleIdToken: String): FbUser
    suspend fun signInWithEmail(email: String, password: String): Boolean
    suspend fun signUpWithEmail(email: String, password: String): Boolean
    suspend fun signOut()
    fun getCurrentUser(): FbUser?
    suspend fun sendPasswordReset(email: String)
}

data class FbUser(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val photoUrl: String?,
    val provider: String = "google"
)