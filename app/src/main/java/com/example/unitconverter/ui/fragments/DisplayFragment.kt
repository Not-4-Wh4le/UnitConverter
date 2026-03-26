package com.example.unitconverter.ui.fragments

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.unitconverter.R
import com.example.unitconverter.databinding.DisplayFragmentBinding
import com.example.unitconverter.domain.model.UnitCategory
import com.example.unitconverter.viewmodel.ConverterViewModel

class DisplayFragment : Fragment(R.layout.display_fragment) {

    private var _binding: DisplayFragmentBinding? = null
    private val viewModel: ConverterViewModel by activityViewModels()
    private val binding
        get() = _binding ?: throw IllegalArgumentException("Binding for DisplayFragmentBinding must be not null")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = DisplayFragmentBinding.bind(view)

        setupLiveData()

        setupCategorySpinner()

    }

    private fun setupLiveData(){
        viewModel.inputValue.observe(viewLifecycleOwner) {
            binding.inputValue.setText(it)
        }

        viewModel.outputValue.observe(viewLifecycleOwner){
            binding.outputValue.setText(it)
        }
    }

    private fun setupCategorySpinner(){

        val categoryNames = viewModel.categories.map { it.name.name}

        val categoryAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categoryNames).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        binding.categorySpinner.adapter = categoryAdapter

        binding.categorySpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener{
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val category = viewModel.categories[position]
                    viewModel.setCategories(category)
                    setupUnitSpinners(category)

                }
                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }
    }

    private fun setupUnitSpinners(category: UnitCategory){
        val unitNames = category.units.map { it.name }

        val fromAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            unitNames
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        binding.fromUnitSpinner.adapter = fromAdapter

        binding.fromUnitSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener{
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    viewModel.setFromUnit(position)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }

        val toAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            unitNames
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        binding.toUnitSpinner.adapter = fromAdapter

        binding.toUnitSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener{
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    viewModel.setToUnit(position)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }

        binding.fromUnitSpinner.setSelection(0)
        binding.toUnitSpinner.setSelection(1)
    }
}