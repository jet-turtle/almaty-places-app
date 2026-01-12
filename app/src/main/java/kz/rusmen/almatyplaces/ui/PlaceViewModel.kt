package kz.rusmen.almatyplaces.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kz.rusmen.almatyplaces.data.local.LocalPlacesDataProvider
import kz.rusmen.almatyplaces.data.model.Category
import kz.rusmen.almatyplaces.data.model.Place

class PlaceViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PlacesUiState())
    val uiState: StateFlow<PlacesUiState> = _uiState.asStateFlow()

    fun updateCurrentScreen(screen: AlmatyPlacesScreen) {
        _uiState.update {
            it.copy(currentScreen = screen)
        }
    }

    fun updateCurrentCategory(selectedCategory: Category) {
        _uiState.update { it ->
            it.copy(
                currentCategory = selectedCategory,
                currentPlaceList = LocalPlacesDataProvider.getAllPlaces()
                    .filter { it.categoryId == selectedCategory.id },
                currentPlace = LocalPlacesDataProvider.getAllPlaces()
                    .firstOrNull { it.categoryId == selectedCategory.id } ?: LocalPlacesDataProvider.defaultPlace
            )
        }
    }

    fun updateCurrentPlace(selectedPlace: Place) {
        _uiState.update {
            it.copy(currentPlace = selectedPlace)
        }
    }
}
