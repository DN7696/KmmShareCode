package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.resources.SharedRes

@Composable
fun RequestPermissionScreen(
    onRequestPermissions: () -> Unit,
    onSkip: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.Colors.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo and Title
            Image(
                painter = appLocalImagePainter(SharedRes.images.car_black),
                contentDescription = "Logo",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = appString(SharedRes.strings.permission_title),
                style = AppTheme.Typography.h1,
                color = AppTheme.Colors.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = appString(SharedRes.strings.permission_description),
                style = AppTheme.Typography.body1,
                color = AppTheme.Colors.onSurface,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Permission Items
            PermissionItem(
                icon = SharedRes.images.car_black,
                title = appString(SharedRes.strings.permission_location_title),
                description = appString(SharedRes.strings.permission_location_description)
            )

            Spacer(modifier = Modifier.height(16.dp))

            PermissionItem(
                icon = SharedRes.images.car_black, // Sử dụng icon phù hợp
                title = appString(SharedRes.strings.permission_notification_title),
                description = appString(SharedRes.strings.permission_notification_description)
            )

            Spacer(modifier = Modifier.height(48.dp))

            PrimaryButton(
                text = appString(SharedRes.strings.permission_allow_button),
                onClick = onRequestPermissions,
                enabled = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(
                onClick = onSkip,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = appString(SharedRes.strings.permission_skip_button),
                    color = AppTheme.Colors.primary
                )
            }
        }
    }
}

@Composable
fun PermissionItem(
    icon: dev.icerock.moko.resources.ImageResource,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = appLocalImagePainter(icon),
            contentDescription = title,
            modifier = Modifier.size(40.dp)
        )

        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f)
        ) {
            Text(
                text = title,
                style = AppTheme.Typography.h3,
                color = AppTheme.Colors.onSurface
            )
            Text(
                text = description,
                style = AppTheme.Typography.body2,
                color = AppTheme.Colors.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}