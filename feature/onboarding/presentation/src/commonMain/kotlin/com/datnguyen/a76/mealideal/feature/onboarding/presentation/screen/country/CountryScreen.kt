package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appString
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.clickableWithRipple
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.Colors
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.AppOutlinedTextField
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.ErrorScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.LoadingScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.PrimaryButton
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.ICountryScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigator
import com.datnguyen.a76.mealideal.core.presentation.BaseScreenState
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country
import org.koin.compose.viewmodel.koinViewModel

class CountryScreen : ICountryScreen {

    @Composable
    override fun getScreen(navController: ICountryNavigator, modifier: Modifier) {
        val viewModel: CountryViewModel = koinViewModel()
        val state by viewModel.state.collectAsState()
        val currentLanguage = appString(SharedRes.strings.current_language)

        when (state) {
            is BaseScreenState.Loading -> {
                LoadingScreen()
            }

            is BaseScreenState.Success -> {
                val data = (state as BaseScreenState.Success<CountryScreenState>).data
                Column(
                    modifier = Modifier.fillMaxSize().background(AppTheme.Colors.background)
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = appString(SharedRes.strings.select_country_title),
                        style = AppTheme.Typography.h5,
                        color = AppTheme.Colors.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    SearchBar(
                        query = data.searchQuery,
                        onQueryChange = viewModel::onSearchQueryChanged
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f)
                    ) {
                        items(
                            key = { country -> country.name.commonName },
                            items =
                                data.countries.filter {
                                    it.name.commonName.contains(
                                        data.searchQuery,
                                        ignoreCase = true
                                    ) ||
                                            it.name.viName.contains(
                                                data.searchQuery,
                                                ignoreCase = true
                                            )
                                }
                        ) { country ->
                            CountryItem(
                                country = country,
                                isSelected = country == data.selectedCountry,
                                currentLanguage = currentLanguage,
                                onClick = {
                                    viewModel.onCountrySelected(country)
                                }
                            )
                        }
                    }

                    // Continue button
                    if (data.selectedCountry != null) {
                        Spacer(modifier = Modifier.height(16.dp))
                        PrimaryButton(
                            onClick = { 
                                navController.onGoToOnboardingScreen(
                                    when (currentLanguage) {
                                        "vi" -> data.selectedCountry.name.viName
                                        else -> data.selectedCountry.name.commonName
                                    }
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = appString(SharedRes.strings.onboarding_continue_button),
                                color = AppTheme.Colors.onPrimary
                            )
                        }
                    }
                }
            }

            is BaseScreenState.Error -> {
                ErrorScreen(
                    errorStringResId = (state as BaseScreenState.Error).messageErrorResId,
                    onRetry = { viewModel.loadCountries() }
                )
            }
        }
    }

}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    AppOutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth(),
        placeholder = appString(SharedRes.strings.search_countries),
        leadingIcon = Icons.Default.Search,
        singleLine = true,
    )
}

@Composable
fun CountryItem(
    country: Country,
    isSelected: Boolean = false,
    currentLanguage: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickableWithRipple(onClickAction = onClick),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth().background(
                    if (isSelected) AppTheme.Colors.primary
                    else AppTheme.Colors.surface
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = when (currentLanguage) {
                    "vi" -> country.name.viName
                    else -> country.name.commonName
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                style = AppTheme.Typography.h6,
                color = if (isSelected) AppTheme.Colors.onPrimary
                else AppTheme.Colors.onSurface
            )
        }
    }
}