package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextAlign
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appColor
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.StringResource

@Composable
fun CommonDialog(
    titleId: StringResource? = null,
    messageId: StringResource,
    confirmTextId: StringResource = SharedRes.strings.permission_dialog_confirm,
    onDismiss: () -> Unit = {},
    onConfirm: (() -> Unit)? = null
) {
    AlertDialog(
        containerColor = appColor(SharedRes.colors.surface),
        onDismissRequest = onDismiss,
        title = if (titleId != null) {
            {
                Text(
                    text = appString(titleId),
                    color = AppTheme.Colors.onSurface,
                    textAlign = TextAlign.Center
                )
            }
        } else null,
        text = {
            Text(
                text = appString(messageId),
                color = AppTheme.Colors.onSurface,
            )
        },
        confirmButton = {
            TextButton(onClick = {
                onConfirm?.invoke()
                onDismiss()
            }) {
                Text(
                    text = appString(confirmTextId),
                    color = AppTheme.Colors.onSurface
                )
            }
        }
    )
}