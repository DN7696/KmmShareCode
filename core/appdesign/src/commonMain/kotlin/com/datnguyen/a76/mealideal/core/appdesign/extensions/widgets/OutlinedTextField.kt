package com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@Composable
fun AppOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    errorMessage: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    textStyle: TextStyle = AppTheme.Typography.body1,
    fullWidth: Boolean = true
) {
    val textFieldModifier = if (fullWidth) {
        modifier.fillMaxWidth()
    } else {
        modifier
    }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = textFieldModifier,
        label = label?.let { { Text(text = it) } },
        placeholder = placeholder?.let { { Text(text = it) } },
        leadingIcon = leadingIcon?.let { { Icon(imageVector = it, contentDescription = null) } },
        trailingIcon = trailingIcon,
        isError = isError,
        enabled = enabled,
        readOnly = readOnly,
        singleLine = singleLine,
        maxLines = maxLines,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = visualTransformation,
        textStyle = textStyle,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            textColor = AppTheme.Colors.onSurface,
            disabledTextColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            backgroundColor = AppTheme.Colors.surface,
            cursorColor = AppTheme.Colors.primary,
            errorCursorColor = AppTheme.Colors.error,
            focusedBorderColor = AppTheme.Colors.primary,
            unfocusedBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            disabledBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.12f),
            errorBorderColor = AppTheme.Colors.error,
            leadingIconColor = AppTheme.Colors.onSurface.copy(alpha = 0.54f),
            disabledLeadingIconColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            errorLeadingIconColor = AppTheme.Colors.error,
            trailingIconColor = AppTheme.Colors.onSurface.copy(alpha = 0.54f),
            disabledTrailingIconColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            errorTrailingIconColor = AppTheme.Colors.error,
            focusedLabelColor = AppTheme.Colors.primary,
            unfocusedLabelColor = AppTheme.Colors.onSurface.copy(alpha = 0.6f),
            disabledLabelColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            errorLabelColor = AppTheme.Colors.error,
            placeholderColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f),
            disabledPlaceholderColor = AppTheme.Colors.onSurface.copy(alpha = 0.38f)
        ),
        shape = RoundedCornerShape(6.dp)
    )

    if (isError && errorMessage != null) {
        Text(
            text = errorMessage,
            color = AppTheme.Colors.error,
            style = AppTheme.Typography.caption,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun SimpleOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String? = null,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    placeholder: String? = null,
) {
    AppOutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        modifier = modifier,
        isError = isError,
        errorMessage = errorMessage,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        placeholder = placeholder
    )
} 