package com.datnguyen.a76.mealideal.feature.main.metrics.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Checkbox
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme.Colors.checkboxColors
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.presentation.utils.displayName

@Composable
fun HealthDetailContent(
    data: HealthMetrics,
    onUpdate: (HealthMetrics) -> Unit
) {
    var newCondition by rememberSaveable { mutableStateOf("") }
    val windowInfo = LocalWindowInfo.current
    val screenHeight = with(LocalDensity.current) {
        windowInfo.containerSize.height.toDp()
    }
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = screenHeight)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false) // weight 1, nhung neu content it thi wrap chu k try stretch
                    .padding(horizontal = 16.dp)
            ) {
                item {
                    Text(
                        text = appString(SharedRes.strings.health_metric_des),
                        style = AppTheme.Typography.h3,
                        color = AppTheme.Colors.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                items(HealthCondition.entries) { condition ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickableWithRipple {
                                val newConditions = if (data.conditions.contains(condition)) {
                                    data.conditions - condition
                                } else {
                                    data.conditions + condition
                                }
                                onUpdate(data.copy(conditions = newConditions))
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = data.conditions.contains(condition),
                            onCheckedChange = { checked ->
                                val newConditions = if (checked) {
                                    data.conditions + condition
                                } else {
                                    data.conditions - condition
                                }
                                onUpdate(data.copy(conditions = newConditions))
                            },
                            colors = checkboxColors,
                            modifier = Modifier.padding(0.dp) // remove default padding
                        )
                        Text(
                            text = condition.displayName(),
                            modifier = Modifier.padding(start = 8.dp),
                            color = AppTheme.Colors.onSurface
                        )
                    }
                }

                if (data.customConditions.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = appString(SharedRes.strings.health_metric_des1),
                            style = AppTheme.Typography.h3,
                            color = AppTheme.Colors.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    items(data.customConditions) { condition ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = condition,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 12.dp, end = 8.dp),
                                color = AppTheme.Colors.onSurface
                            )
                            IconButton(
                                onClick = {
                                    onUpdate(data.copy(
                                        customConditions = data.customConditions - condition
                                    ))
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Remove condition",
                                    tint = AppTheme.Colors.primary
                                )
                            }
                        }
                    }
                }

                // Add some space at the bottom
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Input field at the bottom
            Surface(
                modifier = Modifier.fillMaxWidth(),
                elevation = 8.dp,
                color = AppTheme.Colors.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SimpleOutlinedTextField(
                        value = newCondition,
                        onValueChange = { newCondition = it },
                        modifier = Modifier.weight(1f),
                        label = appString(SharedRes.strings.metric_health_add_condition)
                    )
                    IconButton(
                        onClick = {
                            if (newCondition.isNotBlank()) {
                                onUpdate(data.copy(
                                    customConditions = data.customConditions + newCondition.trim()
                                ))
                                newCondition = ""
                                focusManager.clearFocus()
                                keyboardController?.hide()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add condition",
                            tint = AppTheme.Colors.primary
                        )
                    }
                }
            }
        }
    }
}