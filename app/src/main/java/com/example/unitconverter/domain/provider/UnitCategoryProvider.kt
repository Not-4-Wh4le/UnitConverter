package com.example.unitconverter.domain.provider

import com.example.unitconverter.domain.model.UnitCategory
import com.example.unitconverter.domain.model.UnitCategoryTypes
import com.example.unitconverter.domain.model.UnitItem

object UnitCategoryProvider {

    val categories = listOf(

        UnitCategory(
            name = UnitCategoryTypes.VOLUME,
            units = listOf(
                UnitItem("Milliliters", 1.0),
                UnitItem("Liters", 1000.0),
                UnitItem("Teaspoon", 5.0),
                UnitItem("Tablespoon", 15.0)
            )
        ),

        UnitCategory(
            name = UnitCategoryTypes.DISTANCE,
            units = listOf(
                UnitItem("Meters", 1.0),
                UnitItem("Kilometers", 1000.0),
                UnitItem("Miles", 1609.34)
            )
        ),

        UnitCategory(
            name = UnitCategoryTypes.WEIGHT,
            units = listOf(
                UnitItem("Grams", 1.0),
                UnitItem("Kilograms", 1000.0),
                UnitItem("Pounds", 453.592),
            )
        ),
    )
}