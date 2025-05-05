package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway

fun interface ISavePermissionCancelCount : (Int) -> Unit

class SavePermissionCancelCount(
    private val permissionGateway: PermissionGateway
) : ISavePermissionCancelCount {
    override fun invoke(count: Int) {
        return permissionGateway.savePermissionCancelCount(count)
    }
}