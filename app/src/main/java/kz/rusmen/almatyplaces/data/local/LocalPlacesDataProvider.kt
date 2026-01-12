package kz.rusmen.almatyplaces.data.local

import kz.rusmen.almatyplaces.R
import kz.rusmen.almatyplaces.data.model.Place

object LocalPlacesDataProvider {
    val defaultPlace: Place = Place(id = 1L, categoryId = 1L, title = R.string.title_1, description = R.string.description_1, address = R.string.address_1, img = R.drawable.img_1)

    private val allPlaces = listOf<Place>(
        Place(id = 1L, categoryId = 1L, title = R.string.title_1, description = R.string.description_1, address = R.string.address_1, img = R.drawable.img_1),
        Place(id = 2L, categoryId = 1L, title = R.string.title_2, description = R.string.description_2, address = R.string.address_2, img = R.drawable.img_2),
        Place(id = 3L, categoryId = 1L, title = R.string.title_3, description = R.string.description_3, address = R.string.address_3, img = R.drawable.img_3),
        Place(id = 4L, categoryId = 1L, title = R.string.title_4, description = R.string.description_4, address = R.string.address_4, img = R.drawable.img_4),
        Place(id = 5L, categoryId = 1L, title = R.string.title_5, description = R.string.description_5, address = R.string.address_5, img = R.drawable.img_5),
        Place(id = 6L, categoryId = 1L, title = R.string.title_6, description = R.string.description_6, address = R.string.address_6, img = R.drawable.img_6),
        Place(id = 7L, categoryId = 1L, title = R.string.title_7, description = R.string.description_7, address = R.string.address_7, img = R.drawable.img_7),
        Place(id = 8L, categoryId = 1L, title = R.string.title_8, description = R.string.description_8, address = R.string.address_8, img = R.drawable.img_8),
        Place(id = 9L, categoryId = 1L, title = R.string.title_9, description = R.string.description_9, address = R.string.address_9, img = R.drawable.img_9),
        Place(id = 10L, categoryId = 1L, title = R.string.title_10, description = R.string.description_10, address = R.string.address_10, img = R.drawable.img_10),
        Place(id = 11L, categoryId = 1L, title = R.string.title_11, description = R.string.description_11, address = R.string.address_11, img = R.drawable.img_11),

        Place(id = 12L, categoryId = 2L, title = R.string.title_12, description = R.string.description_12, address = R.string.address_12, img = R.drawable.img_12),
        Place(id = 13L, categoryId = 2L, title = R.string.title_13, description = R.string.description_13, address = R.string.address_13, img = R.drawable.img_13),
        Place(id = 14L, categoryId = 2L, title = R.string.title_14, description = R.string.description_14, address = R.string.address_14, img = R.drawable.img_14),
        Place(id = 15L, categoryId = 2L, title = R.string.title_15, description = R.string.description_15, address = R.string.address_15, img = R.drawable.img_15),
        Place(id = 16L, categoryId = 2L, title = R.string.title_16, description = R.string.description_16, address = R.string.address_16, img = R.drawable.img_16),
        Place(id = 17L, categoryId = 2L, title = R.string.title_17, description = R.string.description_17, address = R.string.address_17, img = R.drawable.img_17),
        Place(id = 18L, categoryId = 2L, title = R.string.title_18, description = R.string.description_18, address = R.string.address_18, img = R.drawable.img_18),
        Place(id = 19L, categoryId = 2L, title = R.string.title_19, description = R.string.description_19, address = R.string.address_19, img = R.drawable.img_19),
        Place(id = 20L, categoryId = 2L, title = R.string.title_20, description = R.string.description_20, address = R.string.address_20, img = R.drawable.img_20),
        Place(id = 21L, categoryId = 2L, title = R.string.title_21, description = R.string.description_21, address = R.string.address_21, img = R.drawable.img_21),
        Place(id = 22L, categoryId = 2L, title = R.string.title_22, description = R.string.description_22, address = R.string.address_22, img = R.drawable.img_22),

        Place(id = 23L, categoryId = 3L, title = R.string.title_23, description = R.string.description_23, address = R.string.address_23, img = R.drawable.img_23),
        Place(id = 24L, categoryId = 3L, title = R.string.title_24, description = R.string.description_24, address = R.string.address_24, img = R.drawable.img_24),
        Place(id = 25L, categoryId = 3L, title = R.string.title_25, description = R.string.description_25, address = R.string.address_25, img = R.drawable.img_25),
        Place(id = 26L, categoryId = 3L, title = R.string.title_26, description = R.string.description_26, address = R.string.address_26, img = R.drawable.img_26),
        Place(id = 27L, categoryId = 3L, title = R.string.title_27, description = R.string.description_27, address = R.string.address_27, img = R.drawable.img_27),
        Place(id = 28L, categoryId = 3L, title = R.string.title_28, description = R.string.description_28, address = R.string.address_28, img = R.drawable.img_28),
        Place(id = 29L, categoryId = 3L, title = R.string.title_29, description = R.string.description_29, address = R.string.address_29, img = R.drawable.img_29),
        Place(id = 30L, categoryId = 3L, title = R.string.title_30, description = R.string.description_30, address = R.string.address_30, img = R.drawable.img_30),
        Place(id = 31L, categoryId = 3L, title = R.string.title_31, description = R.string.description_31, address = R.string.address_31, img = R.drawable.img_31),
        Place(id = 32L, categoryId = 3L, title = R.string.title_32, description = R.string.description_32, address = R.string.address_32, img = R.drawable.img_32),
        Place(id = 33L, categoryId = 3L, title = R.string.title_33, description = R.string.description_33, address = R.string.address_33, img = R.drawable.img_33),
        Place(id = 34L, categoryId = 3L, title = R.string.title_34, description = R.string.description_34, address = R.string.address_34, img = R.drawable.img_34),

        Place(id = 35L, categoryId = 4L, title = R.string.title_35, description = R.string.description_35, address = R.string.address_35, img = R.drawable.img_35),
        Place(id = 36L, categoryId = 4L, title = R.string.title_36, description = R.string.description_36, address = R.string.address_36, img = R.drawable.img_36),
        Place(id = 37L, categoryId = 4L, title = R.string.title_37, description = R.string.description_37, address = R.string.address_37, img = R.drawable.img_37),
        Place(id = 38L, categoryId = 4L, title = R.string.title_38, description = R.string.description_38, address = R.string.address_38, img = R.drawable.img_38),
        Place(id = 39L, categoryId = 4L, title = R.string.title_39, description = R.string.description_39, address = R.string.address_39, img = R.drawable.img_39),
        Place(id = 40L, categoryId = 4L, title = R.string.title_40, description = R.string.description_40, address = R.string.address_40, img = R.drawable.img_40),
        Place(id = 41L, categoryId = 4L, title = R.string.title_41, description = R.string.description_41, address = R.string.address_41, img = R.drawable.img_41),
        Place(id = 42L, categoryId = 4L, title = R.string.title_42, description = R.string.description_42, address = R.string.address_42, img = R.drawable.img_42),
        Place(id = 43L, categoryId = 4L, title = R.string.title_43, description = R.string.description_43, address = R.string.address_43, img = R.drawable.img_43),
        Place(id = 44L, categoryId = 4L, title = R.string.title_44, description = R.string.description_44, address = R.string.address_44, img = R.drawable.img_44),
        Place(id = 45L, categoryId = 4L, title = R.string.title_45, description = R.string.description_45, address = R.string.address_45, img = R.drawable.img_45),
        Place(id = 46L, categoryId = 4L, title = R.string.title_46, description = R.string.description_46, address = R.string.address_46, img = R.drawable.img_46),
        Place(id = 47L, categoryId = 4L, title = R.string.title_47, description = R.string.description_47, address = R.string.address_47, img = R.drawable.img_47),
        Place(id = 48L, categoryId = 4L, title = R.string.title_48, description = R.string.description_48, address = R.string.address_48, img = R.drawable.img_48),

        Place(id = 49L, categoryId = 5L, title = R.string.title_49, description = R.string.description_49, address = R.string.address_49, img = R.drawable.img_49),
        Place(id = 50L, categoryId = 5L, title = R.string.title_50, description = R.string.description_50, address = R.string.address_50, img = R.drawable.img_50),
        Place(id = 51L, categoryId = 5L, title = R.string.title_51, description = R.string.description_51, address = R.string.address_51, img = R.drawable.img_51),
        Place(id = 52L, categoryId = 5L, title = R.string.title_52, description = R.string.description_52, address = R.string.address_52, img = R.drawable.img_52),
        Place(id = 53L, categoryId = 5L, title = R.string.title_53, description = R.string.description_53, address = R.string.address_53, img = R.drawable.img_53),
        Place(id = 54L, categoryId = 5L, title = R.string.title_54, description = R.string.description_54, address = R.string.address_54, img = R.drawable.img_54),
        Place(id = 55L, categoryId = 5L, title = R.string.title_55, description = R.string.description_55, address = R.string.address_55, img = R.drawable.img_55),
        Place(id = 56L, categoryId = 5L, title = R.string.title_56, description = R.string.description_56, address = R.string.address_56, img = R.drawable.img_56),
        Place(id = 57L, categoryId = 5L, title = R.string.title_57, description = R.string.description_57, address = R.string.address_57, img = R.drawable.img_57),
        Place(id = 58L, categoryId = 5L, title = R.string.title_58, description = R.string.description_58, address = R.string.address_58, img = R.drawable.img_58),
        Place(id = 59L, categoryId = 5L, title = R.string.title_59, description = R.string.description_59, address = R.string.address_59, img = R.drawable.img_59),
        Place(id = 60L, categoryId = 5L, title = R.string.title_60, description = R.string.description_60, address = R.string.address_60, img = R.drawable.img_60),
        Place(id = 61L, categoryId = 5L, title = R.string.title_61, description = R.string.description_61, address = R.string.address_61, img = R.drawable.img_61),
        Place(id = 62L, categoryId = 5L, title = R.string.title_62, description = R.string.description_62, address = R.string.address_62, img = R.drawable.img_62),
        Place(id = 63L, categoryId = 5L, title = R.string.title_63, description = R.string.description_63, address = R.string.address_63, img = R.drawable.img_63),
        Place(id = 64L, categoryId = 5L, title = R.string.title_64, description = R.string.description_64, address = R.string.address_64, img = R.drawable.img_64),
    )

    val defaultPlaceList: List<Place> = allPlaces.filter { it.categoryId == defaultPlace.categoryId }

    fun getAllPlaces(): List<Place> = allPlaces

    fun getPlaceById(placeId: Long): Place {
        return allPlaces.firstOrNull { it.id == placeId } ?: defaultPlace
    }
}
