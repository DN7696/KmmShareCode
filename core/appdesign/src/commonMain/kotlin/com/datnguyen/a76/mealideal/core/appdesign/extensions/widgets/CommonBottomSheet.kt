package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonBottomSheet(
    bottomSheetState: SheetState,
    modifier: Modifier = Modifier,
    isVisible: Boolean,
    canDismiss: Boolean = true,
    onDismiss: () -> Unit,
    onSheetShown: () -> Unit = {},
    content: @Composable () -> Unit
) {
    if (!isVisible) return

    LaunchedEffect(bottomSheetState.currentValue) {
        if (bottomSheetState.currentValue == SheetValue.Expanded) {
            onSheetShown()
        }
    }

    ModalBottomSheet(
        modifier = modifier.statusBarsPadding().navigationBarsPadding(),
        onDismissRequest = {
            if (canDismiss) {
                onDismiss()
            }
        },
        dragHandle = { BottomSheetDefaults.DragHandle() }, // thanh kéo mặc định ở trên cùng của bottom sheet
        sheetState = bottomSheetState,
        containerColor = AppTheme.Colors.surface,
        contentWindowInsets = {
            WindowInsets(0) // hide nav bar space
        },
    ) {
        Box(modifier = modifier.padding(bottom = 16.dp)) {
            content()
        }
    }
}