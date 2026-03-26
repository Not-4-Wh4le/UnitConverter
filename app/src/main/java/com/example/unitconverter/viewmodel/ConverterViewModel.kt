package com.example.unitconverter.viewmodel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.unitconverter.domain.model.UnitCategory
import com.example.unitconverter.domain.usecases.ConvertUnitUseCase
import com.example.unitconverter.domain.usecases.GetCategoriesUseCase

class ConverterViewModel : ViewModel() {

    private val MAX_INPUT_LENGTH = 10
    private val getCategoriesUseCase = GetCategoriesUseCase()
    private val convertUnitUseCase = ConvertUnitUseCase()

    val categories = getCategoriesUseCase()

    val units
        get() = categories[selectedCategoryIndex].units

    var selectedCategoryIndex = 0
        private set
    var fromUnitIndex = 0
        private set
    var toUnitIndex = 1
        private set

    private val _inputValue = MutableLiveData("0")
    val inputValue: LiveData<String> = _inputValue;

    private val _outputValue = MutableLiveData("0")
    val outputValue: LiveData<String> = _outputValue

    fun onDigitButtonPressed(digit: String){

        val current = _inputValue.value!!

        if(current.length >= MAX_INPUT_LENGTH || _outputValue.value!!.length >= MAX_INPUT_LENGTH)
            return

        if(current == "0" && digit == "0") return

        _inputValue.value = if (current == "0") digit else "$current$digit"

         update()

    }

    fun onDotButtonPressed(){
        val current = _inputValue.value!!

        if (!current.contains(".")){
            _inputValue.value = "$current."
        }
    }

    fun onDeleteButtonPressed(){
        val current = _inputValue.value!!

        if (current.length > 1)
            _inputValue.value = current.dropLast(1)
        else
            _inputValue.value = "0"

        update()

    }

    fun onClearPressed(){
        _inputValue.value = "0"
        _outputValue.value = "0"
    }

    fun setFromUnit(unitIndex: Int){
        fromUnitIndex = unitIndex
        update()
    }

    fun setToUnit(unitIndex: Int){
        toUnitIndex = unitIndex
        update()
    }

    //будет удалена
    fun setCategories(category: UnitCategory){

      /*  fromUnit = selectedCategory.units.first()
        toUnit = selectedCategory.units[1]*/

        update()
    }

    fun setCategories(categoryIndex: Int){

        if(selectedCategoryIndex == categoryIndex) return

        selectedCategoryIndex = categoryIndex

        fromUnitIndex = 0
        toUnitIndex = 1

        update()
    }

    fun swapUnits(){
        val temp = fromUnitIndex
        fromUnitIndex = toUnitIndex
        toUnitIndex = temp

        update()
    }

    private fun update() {
        val value = _inputValue.value?.toDoubleOrNull() ?: return

        val category = categories[selectedCategoryIndex]
        val fromUnit = category.units[fromUnitIndex]
        val toUnit = category.units[toUnitIndex]

        val result = convertUnitUseCase(value, fromUnit, toUnit)

        val formatted = String.format(java.util.Locale.US, "%.6f", result).trimEnd('0').trimEnd('.')
        _outputValue.value = formatted
    }

}