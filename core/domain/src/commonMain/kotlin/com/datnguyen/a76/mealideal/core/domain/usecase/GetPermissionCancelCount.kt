package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway

fun interface IGetPermissionCancelCount : () -> Int

class GetPermissionCancelCount(
    private val permissionGateway: PermissionGateway
) : IGetPermissionCancelCount {
    override fun invoke(): Int {
        return permissionGateway.getPermissionCancelCount()
    }
}