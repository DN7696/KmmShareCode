package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.resources.SharedRes

/**
 * Khong giong nhu android co the navigate user toi cu the location setting
 *
 * Ios chi cho phep navigate toi man setting general
 *
 * Nen can ui nay de huong dan ho cach di vao detail location setting page
 *
 * Note: May quyen khong quan trong nhu Notification lai co the mo detail = UIApplicationOpenNotificationSettingsURLString
 */
@Composable
actual fun LocationSettingNavigationGuideline() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = appString(SharedRes.strings.location_guide_title),
            style = AppTheme.Typography.subtitle2,
            color = AppTheme.Colors.onSurface
        )
        Text(
            text = appString(SharedRes.strings.location_guide_step_1),
            style = AppTheme.Typography.body2.copy(
                fontStyle = FontStyle.Italic
            ),
            color = AppTheme.Colors.onSurface
        )
        Text(
            text = appString(SharedRes.strings.location_guide_step_2),
            style = AppTheme.Typography.body2.copy(
                fontStyle = FontStyle.Italic
            ),
            color = AppTheme.Colors.onSurface
        )
        Text(
            text = appString(SharedRes.strings.location_guide_step_3),
            style = AppTheme.Typography.body2.copy(
                fontStyle = FontStyle.Italic
            ),
            color = AppTheme.Colors.onSurface
        )
        Text(
            text = appString(SharedRes.strings.location_guide_step_4),
            style = AppTheme.Typography.body2.copy(
                fontStyle = FontStyle.Italic
            ),
            color = AppTheme.Colors.onSurface
        )
        Text(
            text = appString(SharedRes.strings.location_guide_step_5),
            style = AppTheme.Typography.body2.copy(
                fontStyle = FontStyle.Italic
            ),
            color = AppTheme.Colors.onSurface
        )
    }
}