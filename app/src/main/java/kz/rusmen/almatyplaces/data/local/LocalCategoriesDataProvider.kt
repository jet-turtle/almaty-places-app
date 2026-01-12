package kz.rusmen.almatyplaces.data.local

import kz.rusmen.almatyplaces.R
import kz.rusmen.almatyplaces.data.model.Category

object LocalCategoriesDataProvider {
    val defaultCategory = Category(id = 1L, title = R.string.category_1, icon = R.drawable.outline_park_24)

    private val allCategories = listOf<Category>(
        Category(id = 1L, title = R.string.category_1, icon = R.drawable.outline_park_24),
        Category(id = 2L, title = R.string.category_2, icon = R.drawable.outline_account_balance_24),
        Category(id = 3L, title = R.string.category_3, icon = R.drawable.outline_theater_comedy_24),
        Category(id = 4L, title = R.string.category_4, icon = R.drawable.outline_movie_24),
        Category(id = 5L, title = R.string.category_5, icon = R.drawable.outline_attractions_24),
    )

    fun getAllCategories(): List<Category> = allCategories

    fun getCategoryById(catId: Long): Category {
        return allCategories.firstOrNull { it.id == catId } ?: defaultCategory
    }
}
