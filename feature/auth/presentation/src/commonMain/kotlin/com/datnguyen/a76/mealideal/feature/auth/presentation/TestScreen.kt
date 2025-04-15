package com.datnguyen.a76.mealideal.feature.auth.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabsetting.ISettingTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator
//import dev.gitlive.firebase.Firebase
//import dev.gitlive.firebase.auth.FirebaseUser
//import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

class RegisterScreen : IRegisterScreen {
    @Composable
    override fun getScreen(navController: IRegisterNavigator, modifier: Modifier) {
        Column {
            Text("Registerrrrrrrrrrrr Screen")
            Button(onClick = {
                navController.onGoToLogin()
            }, content = {
                Text("Go to LOGIN")
            })
        }
    }

}

class HomeTabScreen : IHomeTabScreen {
    @Composable
    override fun getScreen(navController: IHomeTabNavigator, modifier: Modifier) {
        Text("HOMMEEEE")
    }
}

class SettingTabScreen : ISettingTabScreen {
    @Composable
    override fun getScreen(navController: ISettingTabNavigator, modifier: Modifier) {
        Text("Settittingngg")
    }
}

class ListScreen : IListScreen {
    @Composable
    override fun getScreen(navController: IListNavigator, modifier: Modifier) {
        val posts = (0..16).map { // 1
            Post(
                id = it.toString(),
                title = "Title-#$it",
                description = "Description-#$it",
                author = "Author-#$it",
            )
        }
        Scaffold(
            modifier = modifier,
            topBar = { TopAppBar(title = { Text("List") }) },
            floatingActionButton = {
                FloatingActionButton(navController::fabClicked) {
                    Icon(Icons.Outlined.Add, contentDescription = "")
                }
            },
        ) { paddingValues ->
            LazyColumn(
                state = rememberLazyListState(),
                modifier = Modifier.padding(paddingValues)
            ) {
                items(posts) { post ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.onPostClicked(post) }
                            .padding(16.dp)
                    ) {
                        Text(post.title)
                    }
                }
            }
        }
    }
}

class DetailScreen : IDetailScreen {
    @Composable
    override fun getScreen(navController: IDetailNavigator, modifier: Modifier) {
        val postInput = navController.getPostInitParam() as? Post ?: return

        Scaffold(
            modifier = modifier,
            topBar = {
                TopAppBar(
                    title = { Text("Detail") },
                    navigationIcon = {
                        IconButton(onClick = navController::onBackPressed) {
                            Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
            ) {
                Text(postInput.title)
                Text(postInput.description)
                Text(postInput.author)
            }
        }
    }
}

class CreateScreen : ICreateScreen {
    @Composable
    override fun getScreen(navController: ICreateNavigator, modifier: Modifier) {
        val viewModel: CreateViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()

        Scaffold(
            modifier = modifier,
            topBar = {
                TopAppBar(
                    title = { Text("Create") },
                    navigationIcon = {
                        IconButton(onClick = navController::onBackPressed) {
                            Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                OutlinedTextField(
                    value = state.title,
                    onValueChange = viewModel::onNameChanged,
                    label = { Text("Title") },
                )
                OutlinedTextField(
                    value = state.description,
                    onValueChange = viewModel::onDescriptionChanged,
                    label = { Text("Description") },
                )
            }
        }
    }

}

class CreateViewModel : ViewModel() {
    private val _state = MutableStateFlow(CreateState())
    val state: StateFlow<CreateState> = _state.asStateFlow()

    fun onNameChanged(value: String) {
        _state.update { it.copy(title = value) }
    }

    fun onDescriptionChanged(value: String) {
        _state.update { it.copy(description = value) }
    }
}

data class CreateState(
    val title: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)