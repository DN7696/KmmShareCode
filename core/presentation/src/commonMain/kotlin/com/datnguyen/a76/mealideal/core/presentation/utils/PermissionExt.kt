package com.datnguyen.a76.mealideal.core.presentation.utils

import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.location.LOCATION
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION

fun Permission.getPermissionNameKey(): String {
    return when (this) {
        Permission.LOCATION -> "LocationPermission"
        Permission.REMOTE_NOTIFICATION -> "NotificationPermission"
        else -> this.toString()
    }
}