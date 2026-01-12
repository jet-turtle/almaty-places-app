package kz.rusmen.almatyplaces.ui.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kz.rusmen.almatyplaces.data.model.Category
import kz.rusmen.almatyplaces.data.model.Place

@Composable
fun CategoriesPlacesDetail(
    categories: List<Category>,
    selectedCategoryId: Long,
    onCategoryClick: (Category) -> Unit,
    places: List<Place>,
    selectedPlaceId: Long,
    onPlaceClick: (Place) -> Unit,
    place: Place,
    isLargeScreen: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.weight(1f)
        ) {
            Categories(
                categories = categories,
                selectedCategoryId = selectedCategoryId,
                onClick = onCategoryClick,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Places(
                places = places,
                selectedPlaceId = selectedPlaceId,
                onClick = onPlaceClick,
                modifier = Modifier.weight(1f)
            )
        }
        Detail(
            place = place,
            isCategoryPlacesDetail = isLargeScreen,
            modifier = Modifier.weight(1f)
        )
    }
}
