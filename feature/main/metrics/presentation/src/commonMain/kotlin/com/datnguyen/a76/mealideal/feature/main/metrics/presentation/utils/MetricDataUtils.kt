package com.datnguyen.a76.mealideal.feature.main.metrics.presentation.utils

import HobbiesActivity
import androidx.compose.runtime.Composable
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherSeason

@Composable
fun MetricData.displayName() = appString(when (this) {
    is AgeMetrics -> SharedRes.strings.age_metric_title
    is GenderMetrics -> SharedRes.strings.gender_metric_title
    is LocationMetrics -> SharedRes.strings.location_metric_title
    is HealthMetrics -> SharedRes.strings.health_metric_title
    is WeatherMetrics -> SharedRes.strings.weather_metric_title
    is EatingHistoryMetrics -> SharedRes.strings.eating_history_metric_title
    is HobbiesMetrics -> SharedRes.strings.hobbies_history_metric_title
    else -> SharedRes.strings.empty_default_string
})

@Composable
fun AgeGroup.displayName() = appString(when (this) {
    AgeGroup.CHILD -> SharedRes.strings.metric_age_child
    AgeGroup.TEENAGER -> SharedRes.strings.metric_age_teenager
    AgeGroup.YOUNG_ADULT -> SharedRes.strings.metric_young_adult
    AgeGroup.ADULT -> SharedRes.strings.metric_age_adult
    AgeGroup.MIDDLE_AGED -> SharedRes.strings.metric_age_middle
    AgeGroup.SENIOR -> SharedRes.strings.metric_age_senior
})

@Composable
fun GenderType.displayName() = appString(when (this) {
    GenderType.MALE -> SharedRes.strings.metric_gender_male
    GenderType.FEMALE -> SharedRes.strings.metric_gender_female
    GenderType.OTHER -> SharedRes.strings.metric_gender_other
})

@Composable
fun HealthCondition.displayName() = appString(when (this) {
    HealthCondition.OBESITY -> SharedRes.strings.metric_health_obesity
    HealthCondition.HEART_DISEASE -> SharedRes.strings.metric_health_heart_disease
    HealthCondition.HIGH_BLOOD_PRESSURE -> SharedRes.strings.metric_health_high_blood
    HealthCondition.DIABETES -> SharedRes.strings.metric_health_high_diabetes
    HealthCondition.HYPERLIPIDEMIA -> SharedRes.strings.metric_health_hyperlipidemia
})

@Composable
fun HobbiesActivity.displayName() = appString(when (this) {
    HobbiesActivity.SPORTS -> SharedRes.strings.metric_hobby_sports
    HobbiesActivity.READING -> SharedRes.strings.metric_hobby_reading
    HobbiesActivity.GAMING -> SharedRes.strings.metric_hobby_gaming
    HobbiesActivity.COOKING -> SharedRes.strings.metric_hobby_cooking
    HobbiesActivity.GYM -> SharedRes.strings.metric_hobby_gym
    HobbiesActivity.YOGA -> SharedRes.strings.metric_hobby_yoga
    HobbiesActivity.TRAVELING -> SharedRes.strings.metric_hobby_traveling
    HobbiesActivity.HIKING -> SharedRes.strings.metric_hobby_hiking
    HobbiesActivity.SWIMMING -> SharedRes.strings.metric_hobby_swimming
    HobbiesActivity.CYCLING -> SharedRes.strings.metric_hobby_cycling
    HobbiesActivity.RUNNING -> SharedRes.strings.metric_hobby_running
    HobbiesActivity.MEDITATION -> SharedRes.strings.metric_hobby_meditation
    HobbiesActivity.GARDENING -> SharedRes.strings.metric_hobby_gardening
    HobbiesActivity.PHOTOGRAPHY -> SharedRes.strings.metric_hobby_photography
    HobbiesActivity.DANCING -> SharedRes.strings.metric_hobby_dancing
    HobbiesActivity.MUSIC -> SharedRes.strings.metric_hobby_music
    HobbiesActivity.FOOD_EXPLORING -> SharedRes.strings.metric_hobby_food_exploring
    HobbiesActivity.CAMPING -> SharedRes.strings.metric_hobby_camping
    HobbiesActivity.MARTIAL_ARTS -> SharedRes.strings.metric_hobby_martial_arts
})

@Composable
fun WeatherCondition.displayName() = appString(when (this) {
    WeatherCondition.SUNNY -> SharedRes.strings.weather_sunny
    WeatherCondition.PARTLY_CLOUDY -> SharedRes.strings.weather_partly_cloudy
    WeatherCondition.CLOUDY -> SharedRes.strings.weather_cloudy
    WeatherCondition.RAINY -> SharedRes.strings.weather_rainy
    WeatherCondition.STORMY -> SharedRes.strings.weather_stormy
    WeatherCondition.SNOWY -> SharedRes.strings.weather_snowy
    WeatherCondition.FOGGY -> SharedRes.strings.weather_foggy
    WeatherCondition.WINDY -> SharedRes.strings.weather_windy
})

@Composable
fun WeatherSeason.displayName() = appString(when (this) {
    WeatherSeason.SPRING -> SharedRes.strings.season_spring
    WeatherSeason.SUMMER -> SharedRes.strings.season_summer
    WeatherSeason.AUTUMN -> SharedRes.strings.season_autumn
    WeatherSeason.WINTER -> SharedRes.strings.season_winter
    WeatherSeason.RAINY -> SharedRes.strings.season_rainy
    WeatherSeason.DRY -> SharedRes.strings.season_dry
})