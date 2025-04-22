package com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions

import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import kotlinx.datetime.Clock

private const val DEFAULT_CLICK_THROTTLE_TIME = 300L

fun Modifier.throttleClick(
    onClick: () -> Unit,
    throttleTime: Long = DEFAULT_CLICK_THROTTLE_TIME
): Modifier = composed {
    var lastClickTime by remember { mutableStateOf(0L) }

    clickableWithRipple {
        val currentTime = Clock.System.now().toEpochMilliseconds()
        if (currentTime - lastClickTime >= throttleTime) {
            lastClickTime = currentTime
            onClick()
        }
    }
}

@Composable
fun ItemWithRippleClick(
    onClick: () -> Unit
) {

}