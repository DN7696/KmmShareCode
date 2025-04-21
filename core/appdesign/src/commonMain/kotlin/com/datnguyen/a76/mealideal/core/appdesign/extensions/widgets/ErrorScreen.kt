package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import dev.icerock.moko.resources.StringResource

@Composable
fun ErrorScreen(
    modifier: Modifier = Modifier,
    errorStringResId: StringResource,
    onRetry: () -> Unit,
    retryButtonText: String = "Retry",
    showIcon: Boolean = true
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            if (showIcon) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Error",
                    modifier = Modifier.size(48.dp),
                    tint = AppTheme.Colors.error
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = appString(errorStringResId),
                style = AppTheme.Typography.body1,
                color = AppTheme.Colors.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    contentColor = AppTheme.Colors.primary
                )
            ) {
                Text(text = retryButtonText)
            }
        }
    }
}