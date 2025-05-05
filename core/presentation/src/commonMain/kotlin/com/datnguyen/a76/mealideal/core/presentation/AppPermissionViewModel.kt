package com.datnguyen.a76.mealideal.core.presentation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetPermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetPermissionDeniedAlwaysState
import com.datnguyen.a76.mealideal.core.domain.usecase.ISavePermissionCancelCount
import com.datnguyen.a76.mealideal.core.domain.usecase.ISavePermissionDeniedAlwaysState
import com.datnguyen.a76.mealideal.core.presentation.utils.getPermissionNameKey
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
import org.koin.compose.getKoin
import org.koin.core.component.getScopeName

class AppPermissionViewModel(
    private val permissionsController: PermissionsController,
    private val getPermissionDeniedAlwaysState: IGetPermissionDeniedAlwaysState,
    private val savePermissionDeniedAlwaysState: ISavePermissionDeniedAlwaysState,
    private val getPermissionCancelCount: IGetPermissionCancelCount,
    private val savePermissionCancelCount: ISavePermissionCancelCount,
) : ViewModel() {
    companion object {
        /**
         * Mac dinh viewModel{} func se return SINGLE instance cho tat ca cac lan get
         * Mien la screen nam trong cung 1 stack registry
         *
         * Phai dung KEY de tao new instance de tranh 1 screen bi notify boi screen khac
         */
        @Composable
        fun createThisViewModelInstance(
            controller: PermissionsController,
            key: String,
            getPermissionDeniedAlwaysState: IGetPermissionDeniedAlwaysState = getKoin().get(),
            savePermissionDeniedAlwaysState: ISavePermissionDeniedAlwaysState = getKoin().get(),
            getPermissionCancelCount: IGetPermissionCancelCount = getKoin().get(),
            savePermissionCancelCount: ISavePermissionCancelCount = getKoin().get(),
        ) = viewModel(key = key) {
            AppPermissionViewModel(
                controller,
                getPermissionDeniedAlwaysState,
                savePermissionDeniedAlwaysState,
                getPermissionCancelCount,
                savePermissionCancelCount
            )
        }
    }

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

            newStates[Permission.REMOTE_NOTIFICATION] = getPermissionStateFromCombination(
                currentStateCheck = permissionsController.getPermissionState(Permission.REMOTE_NOTIFICATION),
                isDeniedAlwaysFromPreviousSection = getPermissionDeniedAlwaysState(Permission.REMOTE_NOTIFICATION.getPermissionNameKey())
            )

            newStates[Permission.LOCATION] = getPermissionStateFromCombination(
                currentStateCheck = permissionsController.getPermissionState(Permission.LOCATION),
                isDeniedAlwaysFromPreviousSection = getPermissionDeniedAlwaysState(Permission.LOCATION.getPermissionNameKey())
            )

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
                savePermissionDeniedAlwaysState(permission.getPermissionNameKey(), false)
            } catch (e: DeniedAlwaysException) {
                savePermissionDeniedAlwaysState(permission.getPermissionNameKey(), true)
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
                savePermissionDeniedAlwaysState(permission.toString(), false)
            } catch (e: RequestCanceledException) {
                e.printStackTrace()
                savePermissionDeniedAlwaysState(permission.getPermissionNameKey(), false)
            }
        }
    }

    fun areAllPermissionsGranted(): Boolean {
        return _permissionStates.value.all { it.value == PermissionState.Granted }
    }

    private fun getCancelCount(): Int {
        return getPermissionCancelCount()
    }

    private fun incrementCancelCount() {
        savePermissionCancelCount(getCancelCount() + 1)
    }

    private fun resetCancelCount() {
        savePermissionCancelCount(0)
    }

    private fun getPermissionStateFromCombination(
        currentStateCheck: PermissionState,
        isDeniedAlwaysFromPreviousSection: Boolean
    ): PermissionState {

        // Nếu mới nhat la granted -> ok
        if (currentStateCheck == PermissionState.Granted) return PermissionState.Granted

        // neu moi nhat khong phai grant thi check DeniedAlways trong storage
        // Vi lib nay khong luu DeniedAlways state, no van bao la NoGranted
        if (isDeniedAlwaysFromPreviousSection) return PermissionState.DeniedAlways

        return currentStateCheck
    }
}
