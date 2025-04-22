package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CheckboxColors
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.ContentAlpha
import androidx.compose.material.RadioButtonColors
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appColor
import com.datnguyen.a76.mealideal.core.resources.Dimens
import com.datnguyen.a76.mealideal.core.resources.SharedRes

object AppTheme {

    object Colors {
        val primary: Color
            @Composable
            get() = appColor(SharedRes.colors.primary)

        val secondary: Color
            @Composable
            get() = appColor(SharedRes.colors.secondary)

        val background: Color
            @Composable
            get() = appColor(SharedRes.colors.background)

        val surface: Color
            @Composable
            get() = appColor(SharedRes.colors.surface)

        val error: Color
            @Composable
            get() = appColor(SharedRes.colors.error)

        val onPrimary: Color
            @Composable
            get() = appColor(SharedRes.colors.onPrimary)

        val onSecondary: Color
            @Composable
            get() = appColor(SharedRes.colors.onSecondary)

        val onBackground: Color
            @Composable
            get() = appColor(SharedRes.colors.onBackground)

        val onSurface: Color
            @Composable
            get() = appColor(SharedRes.colors.onSurface)

        val onError: Color
            @Composable
            get() = appColor(SharedRes.colors.onError)

        // Checkbox Colors
        val checkboxColors: CheckboxColors
            @Composable
            get() = CheckboxDefaults.colors(
                checkedColor = AppTheme.Colors.primary,
                uncheckedColor = AppTheme.Colors.onSurface.copy(alpha = 0.6f), // Slightly transparent onSurface
                checkmarkColor = AppTheme.Colors.onPrimary,
                disabledColor = AppTheme.Colors.onSurface.copy(alpha = ContentAlpha.disabled), // Use Material default disabled alpha
                disabledIndeterminateColor = AppTheme.Colors.primary.copy(alpha = ContentAlpha.disabled)
            )

        // RadioButton Colors
        val radioButtonColors: RadioButtonColors
            @Composable
            get() = RadioButtonDefaults.colors(
                selectedColor = AppTheme.Colors.primary,
                unselectedColor = AppTheme.Colors.onSurface.copy(alpha = 0.6f), // Giống màu viền checkbox chưa chọn
                disabledColor = AppTheme.Colors.onSurface.copy(alpha = ContentAlpha.disabled) // Giống màu disabled checkbox
            )
    }

    // Typography
    object Typography {
        val h1 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH1
        )
        val h2 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH2
        )
        val h3 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH3
        )
        val h4 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH4
        )
        val h5 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH5
        )
        val h6 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Bold,
            fontSize = Dimens.textSizeH6
        )

        val body1 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = Dimens.textSizeBody1
        )
        val body2 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = Dimens.textSizeBody2
        )
        val caption = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = Dimens.textSizeCaption
        )
        val overline = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = Dimens.textSizeOverline
        )

        val button = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = Dimens.textSizeButton
        )
        val subtitle1 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = Dimens.textSizeSubtitle1
        )
        val subtitle2 = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = Dimens.textSizeSubtitle2
        )
    }

    // Shapes
    object Shapes {
        val small = RoundedCornerShape(Dimens.cornerRadiusSmall)
        val medium = RoundedCornerShape(Dimens.cornerRadiusMedium)
        val large = RoundedCornerShape(Dimens.cornerRadiusLarge)
        val extraLarge = RoundedCornerShape(Dimens.cornerRadiusExtraLarge)
        val circle = RoundedCornerShape(Dimens.cornerRadiusCircle)
    }
}