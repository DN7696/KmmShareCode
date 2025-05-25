package com.datnguyen.a76.mealideal.feature.main.setting.data.repository

import com.datnguyen.a76.mealideal.composeappgateway.FbAuthGateway
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SignOutGateway

class SignOutRepository(private val nativeAuth: FbAuthGateway) : SignOutGateway {

    override suspend fun signOut(): AppResult<Unit> {
        return AppResult.Success(nativeAuth.signOut())
    }
}