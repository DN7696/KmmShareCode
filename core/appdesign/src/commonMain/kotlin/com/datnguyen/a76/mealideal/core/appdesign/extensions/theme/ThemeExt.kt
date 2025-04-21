package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

val AppTheme.Colors: AppTheme.Colors
    @Composable
    get() = LocalColors.current

val AppTheme.Typography: AppTheme.Typography
    @Composable
    get() = LocalTypography.current

val MaterialTheme.shapes: AppTheme.Shapes
    @Composable
    get() = LocalShapes.current

//@Composable
//fun Modifier.primaryBackground(): Modifier {
//    return this.background(AppTheme.Colors.primary)
//}
//
//@Composable
//fun Modifier.secondaryBackground(): Modifier {
//    return this.background(AppTheme.Colors.secondary)
//}

//@Composable
//fun Text.h1Style(): Text {
//    return this.copy(style = AppTheme.Typography.h1)
//}
//
//@Composable
//fun Text.body1Style(): Text {
//    return this.copy(style = AppTheme.Typography.body1)
//}

//@Composable
//fun CustomButton(
//    text: String,
//    onClick: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Button(
//        onClick = onClick,
//        modifier = modifier,
//        colors = ButtonDefaults.buttonColors(
//            containerColor = AppTheme.Colors.primary
//        ),
//        shape = AppTheme.Shapes.medium
//    ) {
//        Text(
//            text = text,
//            style = AppTheme.Typography.button,
//            color = AppTheme.Colors.onPrimary
//        )
//    }
//}

//// Before
//@Composable
//fun OldComponent() {
//    Text(
//        text = "Hello",
//        style = AppTheme.Typography.h1,
//        color = AppTheme.Colors.primary
//    )
//}
//
//// After
//@Composable
//fun NewComponent() {
//    Text(
//        text = "Hello",
//        style = AppTheme.Typography.h1,
//        color = AppTheme.Colors.primary
//    )
//}