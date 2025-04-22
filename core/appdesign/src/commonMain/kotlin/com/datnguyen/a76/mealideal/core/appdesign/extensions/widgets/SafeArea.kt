package com.datnguyen.a76.mealideal.core.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

@Composable
fun SafeArea(
    modifier: Modifier = Modifier,
    top: Boolean = true,
    bottom: Boolean = true,
    start: Boolean = true,
    end: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize().statusBarsPadding()
            .padding(
                top = if (top) WindowInsets.statusBars.asPaddingValues()
                    .calculateTopPadding() else 0.dp,
                bottom = if (bottom) WindowInsets.navigationBars.asPaddingValues()
                    .calculateBottomPadding() else 0.dp,
                start = if (start) WindowInsets.displayCutout.asPaddingValues()
                    .calculateStartPadding(
                        LayoutDirection.Ltr
                    ) else 0.dp,
                end = if (end) WindowInsets.displayCutout.asPaddingValues()
                    .calculateEndPadding(LayoutDirection.Ltr) else 0.dp
            )
    ) {
        content()
    }
}

@Composable
fun SafeAreaTop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    SafeArea(
        modifier = modifier,
        top = true,
        bottom = false,
        start = false,
        end = false,
        content = content
    )
}

@Composable
fun SafeAreaBottom(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    SafeArea(
        modifier = modifier,
        top = false,
        bottom = true,
        start = false,
        end = false,
        content = content
    )
}

@Composable
fun SafeAreaHorizontal(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    SafeArea(
        modifier = modifier,
        top = false,
        bottom = false,
        start = true,
        end = true,
        content = content
    )
}

@Composable
fun SafeAreaVertical(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    SafeArea(
        modifier = modifier,
        top = true,
        bottom = true,
        start = false,
        end = false,
        content = content
    )
} 