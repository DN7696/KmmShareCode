package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway

fun interface ISavePermissionDeniedAlwaysState : (String, Boolean) -> Unit

class SavePermissionDeniedAlwaysState(
    private val permissionGateway: PermissionGateway
) : ISavePermissionDeniedAlwaysState {
    override fun invoke(permissionString: String, wasDeniedAlwaysByUser: Boolean) {
        return permissionGateway.savePermissionDeniedAlwaysState(permissionString, wasDeniedAlwaysByUser)
    }
}