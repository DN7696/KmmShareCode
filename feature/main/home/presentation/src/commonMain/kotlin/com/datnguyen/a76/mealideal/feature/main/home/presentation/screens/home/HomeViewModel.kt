package com.datnguyen.a76.mealideal.feature.main.home.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.presentation.handleResult
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.IGetMealRecommendationUseCase
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.Nutrition
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getMealRecommendationUseCase: IGetMealRecommendationUseCase
) : ViewModel() {

    // Meal state
    private val _meal = MutableStateFlow<Meal>(getDummyMeal())
    val meal: StateFlow<Meal> = _meal.asStateFlow()

    // User metrics state
    private val _nutrition = MutableStateFlow(
        Nutrition(
            caloriesGoal = 2000,
            caloriesConsumed = 1350,
            proteinGoal = 120,
            proteinConsumed = 75,
            carbsGoal = 250,
            carbsConsumed = 180,
            fatGoal = 60,
            fatConsumed = 40
        )
    )
    val nutrition: StateFlow<Nutrition> = _nutrition.asStateFlow()

    // For testing purposes
    private fun getDummyMeal(): Meal {
        return Meal(
            imageUrl = "https://example.com/meal_image.jpg",
            type = MealType.LUNCH,
            name = "Cơm gà sốt nấm",
            description = "Món cơm gà sốt nấm đậm đà, giàu protein và thơm ngon. Một bữa trưa lý tưởng cho ngày làm việc bận rộn.",
            calories = 550,
            protein = 35,
            carbs = 65,
            fat = 15,
            matchReason = "Phù hợp với mục tiêu tăng cơ, giảm mỡ của bạn"
        )
    }
} 