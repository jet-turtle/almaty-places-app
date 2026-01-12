package kz.rusmen.almatyplaces.ui

import kz.rusmen.almatyplaces.data.local.LocalCategoriesDataProvider
import kz.rusmen.almatyplaces.data.local.LocalPlacesDataProvider
import kz.rusmen.almatyplaces.data.model.Category
import kz.rusmen.almatyplaces.data.model.Place

data class PlacesUiState(
    val currentCategory: Category = LocalCategoriesDataProvider.defaultCategory,
    val currentPlaceList: List<Place> = LocalPlacesDataProvider.defaultPlaceList,
    val currentPlace: Place = LocalPlacesDataProvider.defaultPlace,
    val currentScreen: AlmatyPlacesScreen = AlmatyPlacesScreen.CATEGORIES
)
