package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigator
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthState
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import org.koin.compose.viewmodel.koinViewModel

class RegisterScreen : IRegisterScreen {
    @Composable
    override fun getScreen(navController: IRegisterNavigator, modifier: Modifier) {
        val viewModel: AuthViewModel = koinViewModel()
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var displayName by remember { mutableStateOf("") }
        val authState by viewModel.authState.collectAsState()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppTheme.Colors.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Logo and Title
                Spacer(modifier = Modifier.height(48.dp))
                Image(
                    painter = appLocalImagePainter(SharedRes.images.car_black),
                    contentDescription = "Logo",
                    modifier = Modifier.size(100.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = appString(SharedRes.strings.register_title),
                    style = AppTheme.Typography.h1,
                    color = AppTheme.Colors.primary
                )
                Text(
                    text = appString(SharedRes.strings.register_subtitle),
                    style = AppTheme.Typography.body2,
                    color = AppTheme.Colors.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(32.dp))

                // Name Field
                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = { Text(appString(SharedRes.strings.register_name_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppTheme.Colors.onSurface,
                        cursorColor = AppTheme.Colors.primary,
                        focusedBorderColor = AppTheme.Colors.primary,
                        unfocusedBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                    ),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text(appString(SharedRes.strings.register_email_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppTheme.Colors.onSurface,
                        cursorColor = AppTheme.Colors.primary,
                        focusedBorderColor = AppTheme.Colors.primary,
                        unfocusedBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                    ),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(appString(SharedRes.strings.register_password_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppTheme.Colors.onSurface,
                        cursorColor = AppTheme.Colors.primary,
                        focusedBorderColor = AppTheme.Colors.primary,
                        unfocusedBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Confirm Password Field
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text(appString(SharedRes.strings.register_confirm_password_hint)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = AppTheme.Colors.onSurface,
                        cursorColor = AppTheme.Colors.primary,
                        focusedBorderColor = AppTheme.Colors.primary,
                        unfocusedBorderColor = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Register Button
                when (authState) {
                    is AuthState.Loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.size(48.dp),
                            color = AppTheme.Colors.primary
                        )
                    }
                    is AuthState.Error -> {
                        Text(
                            text = "Error: ${(authState as AuthState.Error).errorEntity}",
                            color = AppTheme.Colors.error,
                            style = AppTheme.Typography.body2
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(
                            text = appString(SharedRes.strings.register_button),
                            onClick = {
                                if (password == confirmPassword) {
//                                    viewModel.signUp(email, password, displayName)
                                }
                            },
                            enabled = email.isNotEmpty() && password.isNotEmpty() &&
                                    confirmPassword.isNotEmpty() && displayName.isNotEmpty() &&
                                    password == confirmPassword
                        )
                    }
                    else -> {
                        PrimaryButton(
                            text = appString(SharedRes.strings.register_button),
                            onClick = {
                                if (password == confirmPassword) {
//                                    viewModel.signUp(email, password, displayName)
                                }
                            },
                            enabled = email.isNotEmpty() && password.isNotEmpty() &&
                                    confirmPassword.isNotEmpty() && displayName.isNotEmpty() &&
                                    password == confirmPassword,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Login Link
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = appString(SharedRes.strings.register_have_account),
                        style = AppTheme.Typography.body2,
                        color = AppTheme.Colors.onSurface.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = appString(SharedRes.strings.register_login),
                        style = AppTheme.Typography.body2,
                        color = AppTheme.Colors.primary,
                        modifier = Modifier.clickable {
                            navController.onGoToLogin()
                        }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}