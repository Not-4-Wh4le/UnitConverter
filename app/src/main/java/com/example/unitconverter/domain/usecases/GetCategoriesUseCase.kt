package com.example.unitconverter.domain.usecases

import com.example.unitconverter.domain.model.UnitCategory
import com.example.unitconverter.domain.provider.UnitCategoryProvider

class GetCategoriesUseCase {

    operator fun invoke() : List<UnitCategory> {
        return UnitCategoryProvider.categories
    }
}