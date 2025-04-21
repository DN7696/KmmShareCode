package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class MetricType {
    Age,
    Gender,
    Health,
    Location,
    Weather,
    EatingHistory,
    Hobbies;

//    val displayName: StringRe
//        get() = when (this) {
//            Age -> "Age"
//            Gender -> "Gender"
//            Health -> "Health"
//            Location -> "Location"
//            Weather -> "Weather"
//            EatingHistory -> "Eating History"
//            Hobbies -> "Hobbies"
//        }
//
//    val icon: String
//        get() = when (this) {
//            Age -> "age_icon"
//            Gender -> "gender_icon"
//            Health -> "health_icon"
//            Location -> "location_icon"
//            Weather -> "weather_icon"
//            EatingHistory -> "eating_history_icon"
//            Hobbies -> "hobbies_icon"
//        }
}