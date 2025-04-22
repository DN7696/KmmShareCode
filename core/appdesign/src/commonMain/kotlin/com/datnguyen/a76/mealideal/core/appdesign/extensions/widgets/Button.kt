package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

enum class ButtonStyle {
    PRIMARY,
    SECONDARY
}

@Composable
private fun AppButton(
    text: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: ButtonStyle = ButtonStyle.PRIMARY,
    fullWidth: Boolean = true,
    height: Int = 48,
    buttonContent: @Composable (() -> Unit)? = null
) {
    val buttonModifier = if (fullWidth) {
        modifier
            .fillMaxWidth()
            .height(height.dp)
    } else {
        modifier.height(height.dp)
    }

    val colors = when (style) {
        ButtonStyle.PRIMARY -> ButtonDefaults.buttonColors(
            backgroundColor = AppTheme.Colors.primary,
            contentColor = AppTheme.Colors.onPrimary,
            disabledBackgroundColor = AppTheme.Colors.onSurface.copy(alpha = 0.12f),
            disabledContentColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f)
        )
        ButtonStyle.SECONDARY -> ButtonDefaults.buttonColors(
            backgroundColor = AppTheme.Colors.secondary,
            contentColor = AppTheme.Colors.onSecondary,
            disabledBackgroundColor = AppTheme.Colors.onSurface.copy(alpha = 0.12f),
            disabledContentColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f)
        )
    }

    Button(
        onClick = onClick,
        modifier = buttonModifier,
        colors = colors,
        shape = RoundedCornerShape(6.dp),
        enabled = enabled
    ) {
        buttonContent?.invoke() ?: Text(text = text ?: "")
    }
}

@Composable
fun PrimaryButton(
    text: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    fullWidth: Boolean = true,
    buttonContent: @Composable (() -> Unit)? = null
) {
    AppButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        style = ButtonStyle.PRIMARY,
        fullWidth = fullWidth,
        buttonContent = buttonContent
    )
}

@Composable
fun SecondaryButton(
    text: String? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    fullWidth: Boolean = true,
    buttonContent: @Composable (() -> Unit)? = null
) {
    AppButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        style = ButtonStyle.SECONDARY,
        fullWidth = fullWidth,
        buttonContent = buttonContent
    )
}