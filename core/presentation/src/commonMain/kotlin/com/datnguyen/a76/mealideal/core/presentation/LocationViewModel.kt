package com.datnguyen.a76.mealideal.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.datnguyen.a76.mealideal.core.domain.model.UserCoreLocation
import com.datnguyen.a76.mealideal.core.domain.usecase.ISaveCurrentLocationToCacheUseCase
import dev.jordond.compass.Location
import dev.jordond.compass.geocoder.Geocoder
import dev.jordond.compass.geocoder.placeOrNull
import dev.jordond.compass.geolocation.Geolocator
import dev.jordond.compass.geolocation.currentLocationOrNull
import dev.jordond.compass.geolocation.mobile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LocationViewModel(
    private val saveCurrentLocationToCacheUseCase: ISaveCurrentLocationToCacheUseCase
) : ViewModel() {
    private val geoLocator: Geolocator = Geolocator.mobile()
    private val _currentLocation = MutableStateFlow<Location?>(null)
    val currentLocation = _currentLocation.asStateFlow()

    private val _locationAddress = MutableStateFlow<String?>(null)
    val locationAddress = _locationAddress.asStateFlow()

    private val _locationServiceEnable = MutableStateFlow<Boolean>(false)
    val locationServiceEnable = _locationServiceEnable.asStateFlow()

    fun getCurrentLocation() {
        viewModelScope.launch {
            val location: Location? = geoLocator.currentLocationOrNull()
            _currentLocation.value = location
            location?.let {
                getPlaceFromCoordinates(location.coordinates.latitude, location.coordinates.longitude)
                saveLocationImmediately(location)
            }
        }
    }

    fun isLocationEnableCheck() {
        viewModelScope.launch {
            _locationServiceEnable.value = geoLocator.isAvailable()
        }
    }

    /**
     * Chỉ cần user allow per 1 lần + get dc location là save ngay, vì co thể user sẽ revoke sau đó
     * Tat nhien can validate data nay vi co the no se thay doi
     */
    private fun saveLocationImmediately(location: Location) {
        viewModelScope.launch {
            saveCurrentLocationToCacheUseCase.invoke(
                UserCoreLocation(
                    lat = location.coordinates.latitude,
                    long = location.coordinates.longitude,
                    name = _locationAddress.value
                )
            )
        }
    }

    private fun getPlaceFromCoordinates(lat: Double, lng: Double) {
        viewModelScope.launch {
            val geocoder = Geocoder()
            val geo = geocoder.placeOrNull(lat, lng)
            _locationAddress.value = "${geo?.street} - ${geo?.country}"
        }
    }

    fun clearData() {
        _currentLocation.value = null
        _locationAddress.value = null
        _locationServiceEnable.value = false
    }
}