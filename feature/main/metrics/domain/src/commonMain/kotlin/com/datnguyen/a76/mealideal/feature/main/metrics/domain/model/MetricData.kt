package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed class MetricData {
    abstract val type: MetricType

    companion object {
        fun getDefaultInitMetricsData() = listOf(
            Age(),
            Gender(),
            Location(),
            Health(),
            Weather(),
            EatingHistory(),
            Hobbies()
        )
    }

    @Serializable
    data class Age(
        val ageGroup: AgeGroup? = null,
        val isExactAge: Boolean = false,
        @SerialName("AgeType")
        override val type: MetricType = MetricType.Age
    ) : MetricData()

    @Serializable
    data class Gender(
        val value: GenderType? = null,
        @SerialName("GenderType")
        override val type: MetricType = MetricType.Gender
    ) : MetricData()

    @Serializable
    data class Location(
        val country: String? = null,
        val region: String? = null,
        val usePreciseLocation: Boolean = false,
        @SerialName("LocationType")
        override val type: MetricType = MetricType.Location
    ) : MetricData()

    @Serializable
    data class Health(
        val conditions: Set<HealthCondition> = emptySet(),
        @SerialName("HealthType")
        override val type: MetricType = MetricType.Health
    ) : MetricData()

    @Serializable
    data class Weather(
        val temperature: Float? = null,
        val humidity: Float? = null,
        @SerialName("WeatherType")
        override val type: MetricType = MetricType.Weather
    ) : MetricData()

    @Serializable
    data class EatingHistory(
        val preferences: Set<FoodPreference> = emptySet(),
        val allergies: Set<Allergy> = emptySet(),
        @SerialName("EatingHistoryType")
        override val type: MetricType = MetricType.EatingHistory
    ) : MetricData()

    @Serializable
    data class Hobbies(
        val activities: Set<Activity> = emptySet(),
        @SerialName("HobbiesType")
        override val type: MetricType = MetricType.Hobbies
    ) : MetricData()
}

@Serializable
enum class AgeGroup {
    YOUNG_ADULT, // 18-25
    ADULT,       // 26-40
    MIDDLE_AGED, // 41-60
    SENIOR;      // 60+

    val displayName: String
        get() = when (this) {
            YOUNG_ADULT -> "18-25 years"
            ADULT -> "26-40 years"
            MIDDLE_AGED -> "41-60 years"
            SENIOR -> "60+ years"
        }
}

@Serializable
enum class GenderType {
    MALE,
    FEMALE,
    OTHER;

    val displayName: String
        get() = when (this) {
            MALE -> "Male"
            FEMALE -> "Female"
            OTHER -> "Other"
        }
}

@Serializable
enum class HealthCondition {
    OBESITY,
    HEART_DISEASE,
    HIGH_BLOOD_PRESSURE,
    DIABETES,
    NONE;

    val displayName: String
        get() = when (this) {
            OBESITY -> "Obesity"
            HEART_DISEASE -> "Heart Disease"
            HIGH_BLOOD_PRESSURE -> "High Blood Pressure"
            DIABETES -> "Diabetes"
            NONE -> "None"
        }
}

@Serializable
enum class FoodPreference {
    VEGETARIAN,
    VEGAN,
    KETO,
    PALEO,
    GLUTEN_FREE;

    val displayName: String
        get() = when (this) {
            VEGETARIAN -> "Vegetarian"
            VEGAN -> "Vegan"
            KETO -> "Keto"
            PALEO -> "Paleo"
            GLUTEN_FREE -> "Gluten Free"
        }
}

@Serializable
enum class Allergy {
    NUTS,
    DAIRY,
    GLUTEN,
    SHELLFISH,
    EGGS;

    val displayName: String
        get() = when (this) {
            NUTS -> "Nuts"
            DAIRY -> "Dairy"
            GLUTEN -> "Gluten"
            SHELLFISH -> "Shellfish"
            EGGS -> "Eggs"
        }
}

@Serializable
enum class Activity {
    SPORTS,
    READING,
    GAMING,
    COOKING,
    TRAVELING;

    val displayName: String
        get() = when (this) {
            SPORTS -> "Sports"
            READING -> "Reading"
            GAMING -> "Gaming"
            COOKING -> "Cooking"
            TRAVELING -> "Traveling"
        }
}