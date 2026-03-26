package com.example.unitconverter.domain.usecases

import com.example.unitconverter.domain.model.UnitItem

class ConvertUnitUseCase {
    operator fun invoke(
        value: Double,
        from: UnitItem,
        to: UnitItem
    ) : Double {
        val coefficent = from.factor / to.factor
        return  value * coefficent
    }
}