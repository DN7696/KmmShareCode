package com.datnguyen.a76.mealideal.core.presentation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.DeniedException
import dev.icerock.moko.permissions.RequestCanceledException
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionState
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.location.LOCATION
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppPermissionViewModel(
    private val permissionsController: PermissionsController,
    private val defaultFactory: SettingsFactory,
) : ViewModel() {
    companion object {
        private const val CANCEL_PERMISSION_COUNT_TIME_KEY = "cancel_permission_count_time"


        /**
         * Mac dinh viewModel{} func se return SINGLE instance cho tat ca cac lan get
         * Mien la screen nam trong cung 1 stack registry
         *
         * Phai dung KEY de tao new instance de tranh 1 screen bi notify boi screen khac
         */
        @Composable
        fun createThisViewModelInstance(
            controller: PermissionsController,
            permissionDataSetting: SettingsFactory,
            key: String
        ) = viewModel(key = key) {
            AppPermissionViewModel(controller, permissionDataSetting)
        }
    }

    private val permissionDataSetting = defaultFactory.create("permission_settings")

    private val _permissionStates = MutableStateFlow(
        mapOf(
            Permission.REMOTE_NOTIFICATION to PermissionState.NotDetermined,
            Permission.LOCATION to PermissionState.NotDetermined
        )
    )
    val permissionStates: StateFlow<Map<Permission, PermissionState>> =
        _permissionStates.asStateFlow()
    private val _showPermissionDialog = MutableStateFlow<Boolean?>(null)
    val showPermissionDialog: StateFlow<Boolean?> = _showPermissionDialog.asStateFlow()

    private val _showPermissionUI = MutableStateFlow<Boolean?>(null)
    val showPermissionUI: StateFlow<Boolean?> = _showPermissionUI.asStateFlow()

    private val _locationPermissionStatus = MutableStateFlow<PermissionState?>(null)
    val locationPermissionStatus: StateFlow<PermissionState?> =
        _locationPermissionStatus.asStateFlow()

    init {
        checkCurrentPermissionState()
    }

    fun checkCurrentPermissionState() {
        viewModelScope.launch {
            val newStates = mutableMapOf<Permission, PermissionState>()
            newStates[Permission.REMOTE_NOTIFICATION] =
                permissionsController.getPermissionState(Permission.REMOTE_NOTIFICATION)
            newStates[Permission.LOCATION] =
                permissionsController.getPermissionState(Permission.LOCATION)

            // Khi DeniedAlways ta da gan o catch
            // Nhung khi request lan tiep theo -> state = NotGrant. Ta phai keep state DeniedAlways
            // Nhung neu state moi = grant thi phai update
            if (_locationPermissionStatus.value != PermissionState.DeniedAlways || newStates[Permission.LOCATION] == PermissionState.Granted)
                _locationPermissionStatus.value = newStates[Permission.LOCATION]

            _permissionStates.value = newStates
            if (!areAllPermissionsGranted() && getCancelCount() < 2) {
                _showPermissionDialog.value = true
            } else {
                _showPermissionDialog.value = false
                _showPermissionUI.value = false
            }
        }
    }

    fun onPermissionDialogConfirm() {
        _showPermissionDialog.value = false
        _showPermissionUI.value = true
    }

    fun onPermissionDialogCancel() {
        _showPermissionDialog.value = false
        _showPermissionUI.value = false
        incrementCancelCount()
    }

    fun provideOrRequestPermission(permission: Permission) {
        viewModelScope.launch {
            try {
                permissionsController.providePermission(permission)
                val currentStates = _permissionStates.value.toMutableMap()
                currentStates[permission] = PermissionState.Granted

                if (areAllPermissionsGranted()) {
                    _showPermissionUI.value = false
                    _showPermissionDialog.value = false
                    resetCancelCount()
                }
                _permissionStates.value = currentStates
            } catch (e: DeniedAlwaysException) {
                val currentStates = _permissionStates.value.toMutableMap()
                currentStates[permission] = PermissionState.DeniedAlways
                _permissionStates.value = currentStates
                if (permission == Permission.LOCATION) {
                    _locationPermissionStatus.value = PermissionState.DeniedAlways
                }
            } catch (e: DeniedException) {
                val currentStates = _permissionStates.value.toMutableMap()
                currentStates[permission] = PermissionState.Denied
                _permissionStates.value = currentStates
            } catch (e: RequestCanceledException) {
                e.printStackTrace()
            }
        }
    }

    fun areAllPermissionsGranted(): Boolean {
        return _permissionStates.value.all { it.value == PermissionState.Granted }
    }

    private fun getCancelCount(): Int {
        return permissionDataSetting.getInt(CANCEL_PERMISSION_COUNT_TIME_KEY, 0)
    }

    private fun incrementCancelCount() {
        permissionDataSetting.putInt(CANCEL_PERMISSION_COUNT_TIME_KEY, getCancelCount() + 1)
    }

    private fun resetCancelCount() {
        permissionDataSetting.putInt(CANCEL_PERMISSION_COUNT_TIME_KEY, 0)
    }
}
