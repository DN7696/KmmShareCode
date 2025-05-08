package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricsPromptGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.history.EatingHistoryMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.hobbies.HobbiesMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsStringUtilUseCase
import dev.icerock.moko.resources.format

class MetricPromptRepository(
    private val mokoResByNativeCall: MokoResByNativeCall,
    private val getMetricsStringUtilUseCase: IGetMetricsStringUtilUseCase
) : MetricsPromptGateway {
    override fun getPromptForMetrics(metrics: List<MetricData>): List<String> {
        val res = mutableListOf<String>()
        metrics.forEach {
            if (it.isMetricHasSetting())
                when (it) {
                    is AgeMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_age.format(
                            getMetricsStringUtilUseCase(it.ageGroup)
                        )
                    )

                    is GenderMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_gender.format(
                            getMetricsStringUtilUseCase(it.genderType)
                        )
                    )

                    is HealthMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_health.format(
                            "(${
                                it.conditions.joinToString("-") { condition ->
                                    getMetricsStringUtilUseCase(condition)
                                }
                            }-${
                                it.customConditions.joinToString("-")
                            })"
                        )
                    )

                    is HobbiesMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_hobbies.format(
                            "(${
                                it.activities.joinToString("-") { condition ->
                                    getMetricsStringUtilUseCase(condition)
                                }
                            })",
                            "(${
                                it.tastePreferences.joinToString("-") { condition ->
                                    getMetricsStringUtilUseCase(condition)
                                }
                            })"
                        )
                    )

                    // TODO: mealId to Meal Name later
                    is EatingHistoryMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_eating_history.format(
                            "(${
                                it.historyMealIds.joinToString("-")
                            })"
                        )
                    )

                    is LocationMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_location.format(
                            it.country ?: "", it.getCurrentLocationDisplayPrompt()
                        )
                    )

                    is WeatherMetrics -> mokoResByNativeCall.getString(
                        SharedRes.strings.prompt_weather.format(
                            "${getMetricsStringUtilUseCase(it.weatherSeason)}",
                            "${getMetricsStringUtilUseCase(it.weatherCondition)}",
                            "${it.temperature}",
                            "${it.humidity}",
                            "Buooir toi"
                        )
                    )

                    else -> null
                }?.let(res::add)
        }
        return res
    }

}