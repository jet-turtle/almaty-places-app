package kz.rusmen.almatyplaces.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: Long,
    val categoryId: Long,
    @StringRes val title: Int,
    @StringRes val description: Int,
    @StringRes val address: Int,
    @DrawableRes val img: Int
)
