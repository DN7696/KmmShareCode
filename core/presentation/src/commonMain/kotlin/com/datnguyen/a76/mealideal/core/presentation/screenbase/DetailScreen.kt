package com.datnguyen.a76.mealideal.core.presentation.screenbase

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Colors
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.primarySurface
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appColor
import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import com.datnguyen.a76.mealideal.core.presentation.doOnErrorState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.resources.SharedRes

@Composable
fun <T : Any> DetailScreen(
    state: DetailScreenState<T>,
    onModeChange: (DetailScreenMode) -> Unit,
    onDataChange: (T) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    onNavigateBack: () -> Unit,
    loadingMessage: String = "Loading...",
    content: @Composable (T, DetailScreenMode, Map<String, String>) -> Unit
) {
    var showUnsavedDialog by remember { mutableStateOf(false) }

    // Handle back button with unsaved changes
    // back cua android

//    BackHandler(enabled = state.hasUnsavedChanges) {
//        showUnsavedDialog = true
//    }

    // Unsaved changes dialog
    if (showUnsavedDialog) {
        UnsavedChangesDialog(
            onSave = {
                showUnsavedDialog = false
                onSave()
            },
            onDiscard = {
                showUnsavedDialog = false
                onCancel()
                onNavigateBack()
            },
            onCancel = {
                showUnsavedDialog = false
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Top App Bar
        TopAppBar(
            title = {
                Text(when (state.mode) {
                    DetailScreenMode.Create -> "Create New"
                    DetailScreenMode.Edit -> "Edit"
                    DetailScreenMode.View -> "Details"
                })
            },
            navigationIcon = {
                IconButton(onClick = {
                    if (state.hasUnsavedChanges) {
                        showUnsavedDialog = true
                    } else {
                        onNavigateBack()
                    }
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                when (state.mode) {
                    DetailScreenMode.View -> {
                        IconButton(onClick = { onModeChange(DetailScreenMode.Edit) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                    }
                    DetailScreenMode.Edit, DetailScreenMode.Create -> {
                        TextButton(
                            onClick = {
                                if (state.hasUnsavedChanges) {
                                    showUnsavedDialog = true
                                } else {
                                    onCancel()
                                }
                            },
                            enabled = !state.isLoading
                        ) {
                            Text("Cancel")
                        }
                        TextButton(
                            onClick = onSave,
                            enabled = !state.isLoading && (
                                    state.hasUnsavedChanges || state.mode == DetailScreenMode.Create
                                    )
                        ) {
                            Text("Save", color = appColor(SharedRes.colors.onError))
                        }
                    }
                }
            }
        )

        // Content based on BaseScreenState
        Box(modifier = Modifier.fillMaxSize()) {
            when {
                state.isLoading -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(loadingMessage)
                    }
                }
                state.isError -> {
                    state.doOnErrorState { errorState ->
                        ErrorMessage(
                            message = errorState.messageErrorResId.toString(), // Convert StringResource
                            modifier = Modifier.align(Alignment.Center),
                            onRetry = {
                                // Retry loading if we have an itemId
                                // You might want to add a retry callback parameter
                            }
                        )
                    }
                }
                state.isSuccess -> {
                    state.doOnSuccessState { successState ->
                        when (val data = successState.data) {
                            is DetailScreenData.ViewMode -> {
                                content(data.data, data.mode, emptyMap())
                            }
                            is DetailScreenData.EditMode -> {
                                content(data.data, data.mode, data.validationErrors)
                            }
                            is DetailScreenData.CreateMode -> {
                                content(data.data, data.mode, data.validationErrors)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorMessage(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null
) {
    Card(
        modifier = modifier.padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colors.primarySurface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = null,
                tint = MaterialTheme.colors.error,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colors.onError,
                textAlign = TextAlign.Center
            )
            onRetry?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = it,
                    colors = ButtonDefaults.buttonColors(
                        contentColor = MaterialTheme.colors.error
                    )
                ) {
                    Text("Retry")
                }
            }
        }
    }
}

@Composable
fun UnsavedChangesDialog(
    onSave: () -> Unit,
    onDiscard: () -> Unit,
    onCancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text("Unsaved Changes") },
        text = { Text("You have unsaved changes. What would you like to do?") },
        confirmButton = {
            TextButton(onClick = onSave) {
                Text("Save")
            }
        },
        dismissButton = {
            Row {
                TextButton(onClick = onDiscard) {
                    Text("Discard")
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(onClick = onCancel) {
                    Text("Cancel")
                }
            }
        }
    )
}