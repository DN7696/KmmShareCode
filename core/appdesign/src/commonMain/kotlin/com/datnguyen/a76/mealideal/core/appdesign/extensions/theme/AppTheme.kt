package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CheckboxColors
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.ContentAlpha
import androidx.compose.material.RadioButtonColors
import androidx.compose.material.RadioButtonDefaults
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
        @get:Composable
        val primary: Color
            get() = appColor(SharedRes.colors.primary)

        @get:Composable
        val secondary: Color
            get() = appColor(SharedRes.colors.secondary)

        @get:Composable
        val background: Color
            get() = appColor(SharedRes.colors.background)

        @get:Composable
        val surface: Color
            get() = appColor(SharedRes.colors.surface)

        @get:Composable
        val error: Color
            get() = appColor(SharedRes.colors.error)

        @get:Composable
        val onPrimary: Color
            get() = appColor(SharedRes.colors.onPrimary)

        @get:Composable
        val onSecondary: Color
            get() = appColor(SharedRes.colors.onSecondary)

        @get:Composable
        val onBackground: Color
            get() = appColor(SharedRes.colors.onBackground)

        @get:Composable
        val onSurface: Color
            get() = appColor(SharedRes.colors.onSurface)

        @get:Composable
        val onError: Color
            get() = appColor(SharedRes.colors.onError)

    }

    // Checkbox Colors
    val checkboxColors: CheckboxColors
        @Composable
        get() = CheckboxDefaults.colors(
            checkedColor = Colors.primary,
            uncheckedColor = Colors.onSurface.copy(alpha = 0.6f), // Slightly transparent onSurface
            checkmarkColor = Colors.onPrimary,
            disabledColor = Colors.onSurface.copy(alpha = ContentAlpha.disabled), // Use Material default disabled alpha
            disabledIndeterminateColor = Colors.primary.copy(alpha = ContentAlpha.disabled)
        )

    // RadioButton Colors
    val radioButtonColors: RadioButtonColors
        @Composable
        get() = RadioButtonDefaults.colors(
            selectedColor = Colors.primary,
            unselectedColor = Colors.onSurface.copy(alpha = 0.6f), // Giống màu viền checkbox chưa chọn
            disabledColor = Colors.onSurface.copy(alpha = ContentAlpha.disabled) // Giống màu disabled checkbox
        )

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