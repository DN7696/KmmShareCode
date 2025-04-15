package com.datnguyen.a76.mealideal.feature.auth.presentation.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthState
import com.datnguyen.a76.mealideal.feature.auth.presentation.AuthViewModel
import com.datnguyen.a76.mealideal.feature.auth.presentation.MyScreen
import org.koin.compose.viewmodel.koinViewModel

class LoginScreen : ILoginScreen {
    @Composable
    override fun getScreen(navController: ILoginNavigator, modifier: Modifier) {
//        Box(modifier = Modifier.padding(50.dp)) {
//            MyScreen()
//        }
//        Column {
//            Text("Login Screen")
//            Button(onClick = {
//                navController.onGoToRegister()
//            }, content = {
//                Text("Go to register")
//            })
//        }
        val viewModel: AuthViewModel = koinViewModel()
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        val authState by viewModel.authState.collectAsState()
        val user by viewModel.user.collectAsState()


        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MyScreen()
            if (user == null) {
                // Platform specific Google Sign In button
                LoginWithGoogleView(viewModel) {
                    navController.onGoToRegister()
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation()
                )

                Spacer(modifier = Modifier.height(16.dp))

                when (authState) {
                    is AuthState.Loading -> CircularProgressIndicator()
                    is AuthState.Error -> Column {
                        Text(
                            text = (authState as AuthState.Error).message,
                            color = Color.Red
                        )
                        Button(
                            onClick = { viewModel.signIn(email, password) }
                        ) {
                            Text("Sign In")
                        }
                    }
                    else -> Button(
                        onClick = { viewModel.signIn(email, password) }
                    ) {
                        Text("Sign In")
                    }
                }
            } else {
                Text("Welcome ${user?.displayName} -- ${user?.email} -- ${user?.uid}")
                Button(
                    onClick = {
                        viewModel.signOut()
                    }
                ) {
                    Text("Sign Out")
                }
                MyScreen()
            }
        }
    }
}