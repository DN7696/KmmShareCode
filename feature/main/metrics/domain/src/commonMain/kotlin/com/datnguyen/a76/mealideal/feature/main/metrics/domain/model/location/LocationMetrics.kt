package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location

import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@Serializable
data class LocationMetrics(
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    val country: String? = null,
    val region: String? = null,
    val usePreciseLocation: Boolean = false,
    val address: String = "",
    val name: String = "",
    val city: String = "",
    val postalCode: String = "",
    val accuracy: Float = 0f,
    var locationName: String? = null,
    var approximateLocation: String? = null,
    @SerialName("LocationType")
    override val type: MetricType = MetricType.Location
) : MetricData() {
    companion object {
        // Vị trí mặc định (có thể đặt ở trung tâm Việt Nam)
        val DEFAULT = LocationMetrics(16.047079, 108.206230) // Đà Nẵng

        // Tạo location từ string "lat,lng"
        fun fromString(locationString: String): LocationMetrics? {
            return try {
                val parts = locationString.split(",")
                if (parts.size >= 2) {
                    val lat = parts[0].trim().toDoubleOrNull()
                    val lng = parts[1].trim().toDoubleOrNull()
                    if (lat != null && lng != null) {
                        LocationMetrics(lat, lng)
                    } else null
                } else null
            } catch (e: Exception) {
                null
            }
        }
    }

    override fun isMetricHasSetting(): Boolean {
        return (latitude != 0.0 && longitude != 0.0) || approximateLocation.isNullOrBlank().not()
    }

    override fun clearMetricSetting() {
        latitude = 0.0
        longitude = 0.0
        locationName = null
        approximateLocation = null
    }

    fun getCurrentLocationInMetrics(): String? {
        return when {
            locationName != null -> locationName!!
            latitude != 0.0 && longitude != 0.0 -> "${latitude}-$longitude"
            approximateLocation != null -> approximateLocation!!
            else -> null
        }
    }

    fun getCurrentLocationDisplayPrompt(): String {
        return locationName ?: approximateLocation ?: ""
    }

    /**
     * Tính khoảng cách đến một vị trí khác (theo km)
     */
    fun distanceTo(other: LocationMetrics): Double {
        val earthRadius = 6371.0 // Bán kính trái đất (km)

        // Chuyển đổi lat/long sang radian
        val lat1Rad = degreesToRadians(latitude)
        val lat2Rad = degreesToRadians(other.latitude)
        val lon1Rad = degreesToRadians(longitude)
        val lon2Rad = degreesToRadians(other.longitude)

        val dLat = lat2Rad - lat1Rad
        val dLon = lon2Rad - lon1Rad

        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(lat1Rad) * cos(lat2Rad) *
                sin(dLon / 2) * sin(dLon / 2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        return earthRadius * c
    }

    /**
     * Kiểm tra xem vị trí có ở trong phạm vi của một vị trí khác không
     */
    fun isWithinRadius(center: LocationMetrics, radiusKm: Double): Boolean {
        return distanceTo(center) <= radiusKm
    }

    private fun degreesToRadians(degrees: Double): Double {
        return degrees * PI / 180.0
    }


    /**
     * Trả về string chi tiết với địa chỉ nếu có
     */
    fun toDetailString(): String {
        val addressPart = if (address.isNotEmpty()) " ($address)" else ""
        return "$latitude,$longitude$addressPart"
    }
}