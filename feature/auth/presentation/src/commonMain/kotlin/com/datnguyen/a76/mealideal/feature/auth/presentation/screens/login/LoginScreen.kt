package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.appfirebase.LoginGoogleView
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthShareViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthState
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import dev.icerock.moko.resources.compose.painterResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

class LoginScreen : ILoginScreen {

    @Composable
    override fun getScreen(
        rootNavController: NavController
    ) {
        // Default scope == current composable
        val viewModel: AuthViewModel = koinViewModel()
        val loginGoogleView: LoginGoogleView = koinInject()

        // Share scope = singleton in Auth Graph
        val authGraphEntry =
            remember { rootNavController.getBackStackEntry(ScreenRouter.AuthFlowEntryRoute) }
        val authViewModel = koinViewModel<AuthShareViewModel>(viewModelStoreOwner = authGraphEntry)
        // Ver hilt
//        val authViewModel: AuthFlowViewModel = hiltViewModel(authGraphEntry)

        var email by rememberSaveable { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        val authState by viewModel.authState.collectAsState()
        val user by viewModel.user.collectAsState()

        LaunchedEffect(Unit) {
            viewModel.resetState()
            password = ""
        }

        LaunchedEffect(user) {
            if (user != null) {
                // Nav phai trong Launch Effect
                rootNavController.navigate(ScreenRouter.OnboardingFlowEntryRoute) {
                    popUpTo(ScreenRouter.AuthFlowEntryRoute) { inclusive = true }
                }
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
                    modifier = Modifier.size(120.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = appString(SharedRes.strings.login_title),
                    style = AppTheme.Typography.h1,
                    color = AppTheme.Colors.primary
                )
                Text(
                    text = appString(SharedRes.strings.login_subtitle),
                    style = AppTheme.Typography.body2,
                    color = AppTheme.Colors.onSurface.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(48.dp))

                // Login Form
                if (user == null) {
                    // Google Sign In
                    loginGoogleView.LoginGoogleView {
                        viewModel.signInWithGoogle(it)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Divider
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Divider(
                            modifier = Modifier.weight(1f),
                            color = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                        )
                        Text(
                            text = appString(SharedRes.strings.login_or),
                            modifier = Modifier.padding(horizontal = 16.dp),
                            style = AppTheme.Typography.body2,
                            color = AppTheme.Colors.onSurface.copy(alpha = 0.6f)
                        )
                        Divider(
                            modifier = Modifier.weight(1f),
                            color = AppTheme.Colors.onSurface.copy(alpha = 0.2f)
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Email Field
                    SimpleOutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = appString(SharedRes.strings.login_email_hint),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    SimpleOutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = appString(SharedRes.strings.login_password_hint),
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Sign In Button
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
                                text = appString(SharedRes.strings.login_button),
                                onClick = { viewModel.signIn(email, password) },
                                enabled = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                            )
                        }

                        else -> {
                            PrimaryButton(
                                text = appString(SharedRes.strings.login_button),
                                onClick = { viewModel.signIn(email, password) },
                                enabled = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Register Link
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = appString(SharedRes.strings.login_no_account),
                            style = AppTheme.Typography.body2,
                            color = AppTheme.Colors.onSurface.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = appString(SharedRes.strings.login_register),
                            style = AppTheme.Typography.body2,
                            color = AppTheme.Colors.primary,
                            modifier = Modifier.clickableWithRipple {
                                rootNavController.navigate(ScreenRouter.RegisterRoute)
                            }
                        )
                    }
                }
            }
        }
    }
}