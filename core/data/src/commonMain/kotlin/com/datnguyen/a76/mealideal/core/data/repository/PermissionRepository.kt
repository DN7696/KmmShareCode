package com.datnguyen.a76.mealideal.core.data.repository

import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.domain.gateway.PermissionGateway

class PermissionRepository(
    defaultFactory: SettingsFactory,
): PermissionGateway {
    companion object {
        private const val PERMISSION_DENIED_ALWAYS_CACHE_KEY = "PermissionRepository.PERMISSION_DENIED_ALWAYS_CACHE_KEY/"
        private const val CANCEL_PERMISSION_COUNT_TIME_KEY = "PermissionRepository.CANCEL_PERMISSION_COUNT_TIME_KEY"
    }
    private val normalSettings = defaultFactory.create("normal_permission_settings")

    override fun savePermissionDeniedAlwaysState(
        permissionString: String,
        wasDeniedAlwaysByUser: Boolean
    ) {
        normalSettings.putBoolean(PERMISSION_DENIED_ALWAYS_CACHE_KEY + permissionString, wasDeniedAlwaysByUser)
    }

    override fun isPermissionDeniedAlwaysState(permissionString: String): Boolean {
        return normalSettings.getBoolean(PERMISSION_DENIED_ALWAYS_CACHE_KEY + permissionString, false)
    }

    override fun getPermissionCancelCount(): Int {
        return normalSettings.getInt(CANCEL_PERMISSION_COUNT_TIME_KEY, 0)
    }

    override fun savePermissionCancelCount(count: Int) {
        normalSettings.putInt(CANCEL_PERMISSION_COUNT_TIME_KEY, count)
    }
}