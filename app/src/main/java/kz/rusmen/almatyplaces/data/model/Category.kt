package kz.rusmen.almatyplaces.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Category(
    val id: Long,
    @StringRes val title: Int,
    @DrawableRes val icon: Int,
)
