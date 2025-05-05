package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway

fun interface IGetPermissionDeniedAlwaysState : (String) -> Boolean

class GetPermissionDeniedAlwaysState(
    private val permissionGateway: PermissionGateway
) : IGetPermissionDeniedAlwaysState {
    override fun invoke(permissionString: String): Boolean {
        return permissionGateway.isPermissionDeniedAlwaysState(permissionString)
    }
}