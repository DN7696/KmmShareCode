package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.navigateSingleTopTo
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthShareViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthState
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import org.koin.compose.viewmodel.koinViewModel

class RegisterScreen : IRegisterScreen{
    @Composable
    override fun getScreen(
        rootNavController: NavController
    ) {
        // Default scope == current composable
        val viewModel: AuthViewModel = koinViewModel()

        // Share scope = singleton in Auth Graph
        val authGraphEntry = remember { rootNavController.getBackStackEntry(ScreenRouter.AuthFlowEntryRoute) }
        val authViewModel = koinViewModel<AuthShareViewModel>(viewModelStoreOwner = authGraphEntry)
        // Ver hilt
//        val authViewModel: AuthFlowViewModel = hiltViewModel(authGraphEntry)

        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var displayName by remember { mutableStateOf("") }
        val authState by viewModel.authState.collectAsState()
        val user by viewModel.user.collectAsState()

        LaunchedEffect(user) {
          if (user != null) {
              rootNavController.navigateSingleTopTo(ScreenRouter.LoginRoute)
          }
        }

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
                SimpleOutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = appString(SharedRes.strings.register_name_hint),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Email Field
                SimpleOutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = appString(SharedRes.strings.register_email_hint),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next,
                        keyboardType = KeyboardType.Email,
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password Field
                SimpleOutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = appString(SharedRes.strings.register_password_hint),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next,
                        keyboardType = KeyboardType.Password,
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Confirm Password Field
                SimpleOutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = appString(SharedRes.strings.register_confirm_password_hint),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done,
                        keyboardType = KeyboardType.Password,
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
                                    viewModel.signUp(email, password, displayName)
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
                                    viewModel.signUp(email, password, displayName)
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
                            // Cach 1
                            rootNavController.navigateSingleTopTo(ScreenRouter.LoginRoute)

                            // Cach 2
//                            rootNavController.popBackStack()
                        }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}