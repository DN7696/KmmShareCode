package com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway

import HobbiesActivity
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeGroup
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.TastePreference
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherSeason

interface MetricsStringUtilGateway {
    fun metricDataDisplayName(metricData: MetricData): String
    fun ageGroupDisplayName(ageGroup: AgeGroup): String
    fun genderTypeDisplayName(genderType: GenderType): String
    fun healthConditionDisplayName(healthCondition: HealthCondition): String
    fun hobbiesActivityDisplayName(hobbiesActivity: HobbiesActivity): String
    fun weatherConditionDisplayName(weatherCondition: WeatherCondition): String
    fun weatherSeasonDisplayName(weatherSeason: WeatherSeason): String
    fun tasteDisplayName(tastePreference: TastePreference): String
    fun mealTypeDisplayName(mealType: MealType): String
}