package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country

import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.presentation.doOnSuccessState
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.BaseViewModel
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IGetCountriesUseCase

class CountryViewModel(
    viewModelHandler: ViewModelHandler<CountryScreenState>,
    private val getCountriesUseCase: IGetCountriesUseCase
) : BaseViewModel<CountryScreenState>(viewModelHandler) {

    init {
        loadCountries()
    }

    fun loadCountries() {
        updateState(BaseScreenState.Loading())
        appResultExecute(
            { getCountriesUseCase() },
            onSuccess = { countries ->
                updateState(
                    BaseScreenState.Success(
                        CountryScreenState(countries = countries)
                    )
                )
            }
        )
    }

    fun onSearchQueryChanged(query: String) {
        state.value.doOnSuccessState { currentState ->
            updateState(
                BaseScreenState.Success(
                    currentState.data.copy(searchQuery = query)
                )
            )
        }
    }

    fun onCountrySelected(country: Country) {
        state.value.doOnSuccessState { currentState ->
            updateState(
                BaseScreenState.Success(
                    currentState.data.copy(selectedCountry = country)
                )
            )
        }
    }
}