package com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@Composable
fun Modifier.clickableWithRipple(
    color: Color = AppTheme.Colors.primary,
    interactionSource: MutableInteractionSource? = null,
    onClickAction: () -> Unit
) = this.clickable(
    interactionSource = remember { interactionSource ?: MutableInteractionSource() },
    indication = ripple(color = AppTheme.Colors.primary),
    onClick = onClickAction
)