package com.datnguyen.a76.mealideal.core.data.repository

import com.datnguyen.a76.mealideal.core.appfirebase.FbAuth
import com.datnguyen.a76.mealideal.core.domain.gateway.CurrentUserGateway
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.result.AppResult

class CurrentUserRepository(private val nativeAuth: FbAuth) : CurrentUserGateway {
    override fun getCurrentUser(): AppResult<User?> {
        val authUser = nativeAuth.getCurrentUser()
        return AppResult.Success(authUser?.let {
            User(
                uid = authUser.uid,
                photoUrl = authUser.photoUrl,
                displayName = authUser.displayName,
                email = authUser.email,
            )
        })
    }
}