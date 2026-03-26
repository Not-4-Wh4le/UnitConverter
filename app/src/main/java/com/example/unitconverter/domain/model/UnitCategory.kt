package com.example.unitconverter.domain.model

data class UnitCategory(
    val name: UnitCategoryTypes,
    val units: List<UnitItem>
)
