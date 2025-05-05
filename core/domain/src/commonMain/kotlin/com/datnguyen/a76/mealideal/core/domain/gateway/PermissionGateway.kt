package com.datnguyen.a76.mealideal.core.domain.gateway

/**
 * Lib per khong save duoc DeniedAways state
 * Phải save lại để phân biệt với notGrant
 */
interface PermissionGateway {
    fun savePermissionDeniedAlwaysState(permissionString: String, wasDeniedAlwaysByUser: Boolean)
    fun isPermissionDeniedAlwaysState(permissionString: String): Boolean
    fun savePermissionCancelCount(count: Int)
    fun getPermissionCancelCount(): Int
}