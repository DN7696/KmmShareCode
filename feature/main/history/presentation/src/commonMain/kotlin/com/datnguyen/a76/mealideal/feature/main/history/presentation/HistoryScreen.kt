package com.datnguyen.a76.mealideal.feature.main.history.presentation
//
//import androidx.compose.runtime.Composable
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxHeight
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.lazy.rememberLazyListState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.Card
//import androidx.compose.material.Icon
//import androidx.compose.material.IconButton
//import androidx.compose.material.LinearProgressIndicator
//import androidx.compose.material.Surface
//import androidx.compose.material.Text
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccountBox
//import androidx.compose.material.icons.filled.Refresh
//import androidx.compose.material.icons.filled.Send
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.saveable.rememberSaveable
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.vector.ImageVector
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.unit.dp
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appRemoteAsyncImage
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SecondaryButton
//import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
//import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
//import com.datnguyen.a76.mealideal.core.resources.SharedRes
//import dev.icerock.moko.resources.StringResource
//import org.koin.compose.viewmodel.koinViewModel
//
//@Composable
//fun MealHistoryScreen(
////    viewModel: HistoryViewModel = koinViewModel()
//) {
////    val historyState by viewModel.historyState.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        // Header
//        Text(
//            text = "Lịch sử bữa ăn",
//            style = AppTheme.Typography.h1,
//            modifier = Modifier.padding(vertical = 16.dp)
//        )
//
//        // Calendar strip for date selection
//        DateSelectionStrip(
//            dates = viewModel.availableDates,
//            selectedDate = viewModel.selectedDate.value,
//            onDateSelected = { viewModel.selectDate(it) }
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // History content
//        when (historyState) {
//            is HistoryState.Loading -> {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            }
//
//            is HistoryState.Success -> {
//                val meals = (historyState as HistoryState.Success).meals
//                if (meals.isEmpty()) {
//                    // Empty state
//                    EmptyHistoryView()
//                } else {
//                    // List of meals for the selected day
//                    LazyColumn {
//                        items(meals) { meal ->
//                            HistoryMealItem(
//                                meal = meal,
//                                onItemClick = { viewModel.showMealDetails(it) }
//                            )
//                            Divider()
//                        }
//                    }
//                }
//            }
//
//            is HistoryState.Error -> {
//                ErrorView(
//                    message = (historyState as HistoryState.Error).message,
//                    onRetry = { viewModel.loadHistory() }
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun MetricsProfileScreen(
//    viewModel: MetricsViewModel = koinViewModel()
//) {
//    val metricsState by viewModel.metricsState.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        // Header
//        Text(
//            text = "Thông tin cá nhân",
//            style = AppTheme.Typography.h1
//        )
//        Text(
//            text = "Cập nhật thông tin để nhận gợi ý món ăn phù hợp hơn",
//            style = AppTheme.Typography.body2,
//            color = AppTheme.Colors.onBackground.copy(alpha = 0.6f)
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        // Metrics sections
//        LazyColumn {
//            item {
//                MetricSection(
//                    title = "Thông tin cơ bản",
//                    icon = Icons.Default.Person,
//                    content = {
//                        MetricItem(
//                            label = "Độ tuổi",
//                            value = metricsState.ageGroup.displayName,
//                            onClick = { /* Open age selection sheet */ }
//                        )
//                        MetricItem(
//                            label = "Giới tính",
//                            value = metricsState.gender.displayName,
//                            onClick = { /* Open gender selection sheet */ }
//                        )
//                    }
//                )
//            }
//
//            item {
//                MetricSection(
//                    title = "Sức khỏe",
//                    icon = Icons.Default.Favorite,
//                    content = {
//                        MetricItem(
//                            label = "Tình trạng sức khỏe",
//                            value = if (metricsState.healthConditions.isEmpty())
//                                "Không có" else
//                                "${metricsState.healthConditions.size} tình trạng",
//                            onClick = { /* Open health selection sheet */ }
//                        )
//                        MetricItem(
//                            label = "Dị ứng",
//                            value = if (metricsState.allergies.isEmpty())
//                                "Không có" else
//                                "${metricsState.allergies.size} loại",
//                            onClick = { /* Open allergies selection sheet */ }
//                        )
//                    }
//                )
//            }
//
//            item {
//                MetricSection(
//                    title = "Sở thích",
//                    icon = Icons.Default.Star,
//                    content = {
//                        MetricItem(
//                            label = "Món ăn yêu thích",
//                            value = if (metricsState.foodPreferences.isEmpty())
//                                "Chưa có thông tin" else
//                                "${metricsState.foodPreferences.size} loại",
//                            onClick = { /* Open food preferences sheet */ }
//                        )
//                        MetricItem(
//                            label = "Hoạt động thể thao",
//                            value = metricsState.activityLevel.displayName,
//                            onClick = { /* Open activity selection sheet */ }
//                        )
//                    }
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun RecipeDetailsScreen(
//    mealId: String,
//    viewModel: RecipeViewModel = koinViewModel()
//) {
//    // Load recipe details for the given mealId
//    LaunchedEffect(mealId) {
//        viewModel.loadRecipe(mealId)
//    }
//
//    val recipeState by viewModel.recipeState.collectAsState()
//
//    when (recipeState) {
//        is RecipeState.Loading -> {
//            LoadingScreen()
//        }
//
//        is RecipeState.Success -> {
//            val recipe = (recipeState as RecipeState.Success).recipe
//
//            Column(modifier = Modifier.fillMaxSize()) {
//                // Image and basic info
//                Box(modifier = Modifier.fillMaxHeight(0.35f)) {
//                    AsyncImage(
//                        model = recipe.imageUrl,
//                        contentDescription = recipe.name,
//                        contentScale = ContentScale.Crop,
//                        modifier = Modifier.fillMaxSize()
//                    )
//
//                    // Back button
//                    IconButton(
//                        onClick = { /* Navigate back */ },
//                        modifier = Modifier
//                            .padding(16.dp)
//                            .align(Alignment.TopStart)
//                            .size(48.dp)
//                            .background(
//                                color = AppTheme.Colors.surface.copy(alpha = 0.7f),
//                                shape = CircleShape
//                            )
//                    ) {
//                        Icon(
//                            imageVector = Icons.Default.ArrowBack,
//                            contentDescription = "Back",
//                            tint = AppTheme.Colors.onSurface
//                        )
//                    }
//                }
//
//                // Recipe content
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(16.dp)
//                ) {
//                    // Title and basic info
//                    Text(
//                        text = recipe.name,
//                        style = AppTheme.Typography.h1
//                    )
//
//                    Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(vertical = 8.dp),
//                        horizontalArrangement = Arrangement.spacedBy(16.dp)
//                    ) {
//                        RecipeMetaInfo(
//                            icon = Icons.Default.AccessTime,
//                            label = "Thời gian",
//                            value = recipe.cookTime
//                        )
//                        RecipeMetaInfo(
//                            icon = Icons.Default.Restaurant,
//                            label = "Độ khó",
//                            value = recipe.difficulty
//                        )
//                        RecipeMetaInfo(
//                            icon = Icons.Default.Group,
//                            label = "Khẩu phần",
//                            value = "${recipe.servings} người"
//                        )
//                    }
//
//                    Divider(modifier = Modifier.padding(vertical = 16.dp))
//
//                    // Ingredients & Instructions in a scrollable area
//                    LazyColumn {
//                        item {
//                            Text(
//                                text = "Nguyên liệu",
//                                style = AppTheme.Typography.h3,
//                                modifier = Modifier.padding(bottom = 8.dp)
//                            )
//
//                            recipe.ingredients.forEach { ingredient ->
//                                Row(
//                                    modifier = Modifier
//                                        .fillMaxWidth()
//                                        .padding(vertical = 4.dp),
//                                    verticalAlignment = Alignment.CenterVertically
//                                ) {
//                                    Box(
//                                        modifier = Modifier
//                                            .size(8.dp)
//                                            .background(
//                                                AppTheme.Colors.primary,
//                                                CircleShape
//                                            )
//                                    )
//                                    Spacer(modifier = Modifier.width(12.dp))
//                                    Text(
//                                        text = "${ingredient.amount} ${ingredient.unit} ${ingredient.name}",
//                                        style = AppTheme.Typography.body1
//                                    )
//                                }
//                            }
//                        }
//
//                        item {
//                            Divider(modifier = Modifier.padding(vertical = 16.dp))
//
//                            Text(
//                                text = "Hướng dẫn",
//                                style = AppTheme.Typography.h3,
//                                modifier = Modifier.padding(bottom = 8.dp)
//                            )
//
//                            recipe.instructions.forEachIndexed { index, instruction ->
//                                Row(
//                                    modifier = Modifier
//                                        .fillMaxWidth()
//                                        .padding(vertical = 8.dp)
//                                ) {
//                                    Box(
//                                        contentAlignment = Alignment.Center,
//                                        modifier = Modifier
//                                            .size(24.dp)
//                                            .background(
//                                                AppTheme.Colors.primary,
//                                                CircleShape
//                                            )
//                                    ) {
//                                        Text(
//                                            text = "${index + 1}",
//                                            color = AppTheme.Colors.onPrimary,
//                                            style = AppTheme.Typography.body2
//                                        )
//                                    }
//                                    Spacer(modifier = Modifier.width(16.dp))
//                                    Text(
//                                        text = instruction,
//                                        style = AppTheme.Typography.body1
//                                    )
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        is RecipeState.Error -> {
//            ErrorScreen(
//                errorStringResId = R.string.recipe_load_error,
//                onRetry = { viewModel.loadRecipe(mealId) }
//            )
//        }
//    }
//}
//
//@Composable
//fun WeeklyMealPlanScreen(
//    viewModel: MealPlanViewModel = koinViewModel()
//) {
//    val planState by viewModel.planState.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        // Header with week selector
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "Kế hoạch bữa ăn",
//                style = AppTheme.Typography.h1
//            )
//
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                IconButton(onClick = { viewModel.previousWeek() }) {
//                    Icon(
//                        imageVector = Icons.Default.KeyboardArrowLeft,
//                        contentDescription = "Tuần trước"
//                    )
//                }
//
//                Text(
//                    text = viewModel.currentWeekLabel.value,
//                    style = AppTheme.Typography.subtitle1
//                )
//
//                IconButton(onClick = { viewModel.nextWeek() }) {
//                    Icon(
//                        imageVector = Icons.Default.KeyboardArrowRight,
//                        contentDescription = "Tuần sau"
//                    )
//                }
//            }
//        }
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        // Weekly plan content
//        when (planState) {
//            is MealPlanState.Loading -> {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            }
//
//            is MealPlanState.Success -> {
//                val weekPlan = (planState as MealPlanState.Success).weekPlan
//
//                LazyColumn {
//                    weekPlan.days.forEach { day ->
//                        item {
//                            DayMealPlan(
//                                day = day,
//                                onMealClick = { meal -> /* Show meal details */ },
//                                onAddMeal = { dayOfWeek, mealType -> /* Add meal for this slot */ }
//                            )
//
//                            Spacer(modifier = Modifier.height(16.dp))
//                        }
//                    }
//
//                    // Summary section
//                    item {
//                        Card(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(vertical = 8.dp),
//                            elevation = 2.dp
//                        ) {
//                            Column(
//                                modifier = Modifier.padding(16.dp)
//                            ) {
//                                Text(
//                                    text = "Tóm tắt dinh dưỡng hàng tuần",
//                                    style = AppTheme.Typography.h4
//                                )
//
//                                Spacer(modifier = Modifier.height(16.dp))
//
//                                // Weekly nutrition progress bars
//                                NutritionProgressBar(
//                                    label = "Calo",
//                                    current = weekPlan.totalCalories,
//                                    target = weekPlan.targetCalories,
//                                    color = AppTheme.Colors.primary
//                                )
//
//                                NutritionProgressBar(
//                                    label = "Protein",
//                                    current = weekPlan.totalProtein,
//                                    target = weekPlan.targetProtein,
//                                    color = Color(0xFF4CAF50)
//                                )
//
//                                NutritionProgressBar(
//                                    label = "Carb",
//                                    current = weekPlan.totalCarbs,
//                                    target = weekPlan.targetCarbs,
//                                    color = Color(0xFFFFC107)
//                                )
//
//                                NutritionProgressBar(
//                                    label = "Chất béo",
//                                    current = weekPlan.totalFat,
//                                    target = weekPlan.targetFat,
//                                    color = Color(0xFFFF5722)
//                                )
//                            }
//                        }
//
//                        Spacer(modifier = Modifier.height(16.dp))
//
//                        // Generate Shopping List button
//                        Button(
//                            onClick = { /* Generate shopping list */ },
//                            modifier = Modifier.fillMaxWidth()
//                        ) {
//                            Icon(
//                                imageVector = Icons.Default.ShoppingCart,
//                                contentDescription = null
//                            )
//                            Spacer(modifier = Modifier.width(8.dp))
//                            Text("Tạo danh sách mua sắm")
//                        }
//                    }
//                }
//            }
//
//            is MealPlanState.Error -> {
//                ErrorView(
//                    message = (planState as MealPlanState.Error).message,
//                    onRetry = { viewModel.loadMealPlan() }
//                )
//            }
//        }
//    }
//}