package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.zeroValue
import platform.CoreGraphics.CGRect
import platform.UIKit.UIApplication
import platform.UIKit.UIColor
import platform.UIKit.UIView
import platform.UIKit.UIWindow
import platform.UIKit.UINavigationBar
import platform.UIKit.statusBarManager

/**
 * Ios không giống android
 *
 *
 * Android phải làm 2 việc là
 * 1. Set màu bg cho bar
 * 2. set icon dark/light tương ứng với độ sáng của màu bg đó
 *
 * Còn ở đây ios thông minh hơn, nó chỉ cần làm Step 1
 *
 * Step2 icon sẽ tự adaptive theo
 */
@Composable
actual fun SystemAppearance(
    systemBarColor: Color,
    content: @Composable () -> Unit
) {
    val statusBar = statusBarView()
    SideEffect {
        statusBar.backgroundColor = systemBarColor.toUIColor()
        UINavigationBar.appearance().backgroundColor = systemBarColor.toUIColor()
    }

    content()
}

@OptIn(ExperimentalForeignApi::class)
@Composable
private fun statusBarView() = remember {
    val keyWindow: UIWindow? =
        UIApplication.sharedApplication.windows.firstOrNull { (it as? UIWindow)?.isKeyWindow() == true } as? UIWindow
    val tag = 3848245L // https://stackoverflow.com/questions/56651245/how-to-change-the-status-bar-background-color-and-text-color-on-ios-13

    keyWindow?.viewWithTag(tag)?.let {
        it
    } ?: run {
        val height =
            keyWindow?.windowScene?.statusBarManager?.statusBarFrame ?: zeroValue<CGRect>()
        val statusBarView = UIView(frame = height)
        statusBarView.tag = tag
        statusBarView.layer.zPosition = 999999.0
        keyWindow?.addSubview(statusBarView)
        statusBarView
    }
}

private fun Color.toUIColor(): UIColor = UIColor(
    red = this.red.toDouble(),
    green = this.green.toDouble(),
    blue = this.blue.toDouble(),
    alpha = this.alpha.toDouble()
)