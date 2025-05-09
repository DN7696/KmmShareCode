package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import HobbiesActivity
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsStringUtilGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.TastePreference
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherSeason
import dev.icerock.moko.resources.desc.desc

class MetricUtilStringRepository(
    private val nativeCall: MokoResByNativeCall
): MetricsStringUtilGateway {
    override fun metricDataDisplayName(metricData: MetricData): String {
        return nativeCall.getString(
            when (metricData) {
                is AgeMetrics -> SharedRes.strings.age_metric_title
                is GenderMetrics -> SharedRes.strings.gender_metric_title
                is LocationMetrics -> SharedRes.strings.location_metric_title
                is HealthMetrics -> SharedRes.strings.health_metric_title
                is WeatherMetrics -> SharedRes.strings.weather_metric_title
                is EatingHistoryMetrics -> SharedRes.strings.eating_history_metric_title
                is HobbiesMetrics -> SharedRes.strings.hobbies_history_metric_title
                else -> SharedRes.strings.empty_default_string
            }.desc()
        )
    }

    override fun ageGroupDisplayName(ageGroup: AgeGroup): String {
        return nativeCall.getString(
            when (ageGroup) {
                AgeGroup.CHILD -> SharedRes.strings.metric_age_child
                AgeGroup.TEENAGER -> SharedRes.strings.metric_age_teenager
                AgeGroup.YOUNG_ADULT -> SharedRes.strings.metric_young_adult
                AgeGroup.ADULT -> SharedRes.strings.metric_age_adult
                AgeGroup.MIDDLE_AGED -> SharedRes.strings.metric_age_middle
                AgeGroup.SENIOR -> SharedRes.strings.metric_age_senior
            }.desc()
        )
    }

    override fun genderTypeDisplayName(genderType: GenderType): String {
        return nativeCall.getString(
            when(genderType) {
                GenderType.MALE -> SharedRes.strings.metric_gender_male
                GenderType.FEMALE -> SharedRes.strings.metric_gender_female
                GenderType.OTHER -> SharedRes.strings.metric_gender_other
            }.desc()
        )
    }

    override fun healthConditionDisplayName(healthCondition: HealthCondition): String {
        return nativeCall.getString(
            when(healthCondition) {
                HealthCondition.OBESITY -> SharedRes.strings.metric_health_obesity
                HealthCondition.HEART_DISEASE -> SharedRes.strings.metric_health_heart_disease
                HealthCondition.HIGH_BLOOD_PRESSURE -> SharedRes.strings.metric_health_high_blood
                HealthCondition.DIABETES -> SharedRes.strings.metric_health_high_diabetes
                HealthCondition.HYPERLIPIDEMIA -> SharedRes.strings.metric_health_hyperlipidemia
            }.desc()
        )
    }

    override fun hobbiesActivityDisplayName(hobbiesActivity: HobbiesActivity): String {
        return nativeCall.getString(
            when(hobbiesActivity) {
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
            }.desc()
        )
    }

    override fun weatherConditionDisplayName(weatherCondition: WeatherCondition): String {
        return nativeCall.getString(
            when(weatherCondition) {
                WeatherCondition.SUNNY -> SharedRes.strings.weather_sunny
                WeatherCondition.PARTLY_CLOUDY -> SharedRes.strings.weather_partly_cloudy
                WeatherCondition.CLOUDY -> SharedRes.strings.weather_cloudy
                WeatherCondition.RAINY -> SharedRes.strings.weather_rainy
                WeatherCondition.STORMY -> SharedRes.strings.weather_stormy
                WeatherCondition.SNOWY -> SharedRes.strings.weather_snowy
                WeatherCondition.FOGGY -> SharedRes.strings.weather_foggy
                WeatherCondition.WINDY -> SharedRes.strings.weather_windy
            }.desc()
        )
    }

    override fun weatherSeasonDisplayName(weatherSeason: WeatherSeason): String {
        return nativeCall.getString(
            when(weatherSeason) {
                WeatherSeason.SPRING -> SharedRes.strings.season_spring
                WeatherSeason.SUMMER -> SharedRes.strings.season_summer
                WeatherSeason.AUTUMN -> SharedRes.strings.season_autumn
                WeatherSeason.WINTER -> SharedRes.strings.season_winter
                WeatherSeason.RAINY -> SharedRes.strings.season_rainy
                WeatherSeason.DRY -> SharedRes.strings.season_dry
            }.desc()
        )
    }

    override fun tasteDisplayName(tastePreference: TastePreference): String {
        return nativeCall.getString(
            when(tastePreference) {
                TastePreference.SWEET -> SharedRes.strings.taste_sweet
                TastePreference.SALTY -> SharedRes.strings.taste_salty
                TastePreference.SPICY -> SharedRes.strings.taste_spicy
                TastePreference.SOUR -> SharedRes.strings.taste_sour
                TastePreference.BITTER -> SharedRes.strings.taste_bitter
                TastePreference.BLAND -> SharedRes.strings.taste_bland
            }.desc()
        )
    }

    override fun mealTypeDisplayName(mealType: MealType): String {
        return nativeCall.getString(
            when(mealType) {
                MealType.BREAKFAST -> SharedRes.strings.meal_breakfast
                MealType.LUNCH -> SharedRes.strings.meal_lunch
                MealType.DINNER -> SharedRes.strings.meal_dinner
                MealType.SNACK -> SharedRes.strings.meal_snack
            }.desc()
        )
    }
}