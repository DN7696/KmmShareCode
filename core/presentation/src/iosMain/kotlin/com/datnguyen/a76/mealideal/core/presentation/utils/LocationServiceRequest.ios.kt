package com.datnguyen.a76.mealideal.core.presentation.utils

import androidx.compose.runtime.Composable
import platform.UIKit.UIApplication
import platform.Foundation.NSURL
import platform.UIKit.UIApplicationOpenSettingsURLString
//import platform.UIKit.UIApplicationOpenNotificationSettingsURLString

@Composable
actual fun openLocationServiceSettings() {
    val url = NSURL.URLWithString(UIApplicationOpenSettingsURLString)
    if (url != null) {
        UIApplication.sharedApplication.openURL(url)
    }
}

@Composable
actual fun openAppSettings() {
    val url = NSURL.URLWithString(UIApplicationOpenSettingsURLString)
    if (url != null) {
        UIApplication.sharedApplication.openURL(url)
    }
}
