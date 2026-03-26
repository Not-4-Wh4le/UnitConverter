package com.example.unitconverter.ui.fragments.premium
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.unitconverter.R
import com.example.unitconverter.databinding.DisplayFragmentBinding
import com.example.unitconverter.viewmodel.ConverterViewModel

class DisplayFragment : Fragment(R.layout.display_fragment) {

    private var _binding: DisplayFragmentBinding? = null
    private val viewModel: ConverterViewModel by activityViewModels()
    private val binding
        get() = _binding ?: throw IllegalArgumentException("Binding for DisplayFragmentBinding must be not null")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = DisplayFragmentBinding.bind(view)

        setupSwapButton()

        copyButtonSetup()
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
            categoryNames
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        binding.categorySpinner.adapter = categoryAdapter

        binding.categorySpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener{
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    viewModel.setCategories(position)
                    setupUnitSpinners()
                }
                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }

    }

    private fun setupUnitSpinners(){
        val unitNames = viewModel.units.map { it.name }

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
        binding.toUnitSpinner.adapter = toAdapter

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
        binding.fromUnitSpinner.setSelection(viewModel.fromUnitIndex)
        binding.toUnitSpinner.setSelection(viewModel.toUnitIndex)
    }

    private fun setupSwapButton(){
        binding.swapButton.setOnClickListener {
            viewModel.swapUnits()
            binding.toUnitSpinner.setSelection(viewModel.toUnitIndex)
            binding.fromUnitSpinner.setSelection(viewModel.fromUnitIndex)
        }
    }

    private fun copyButtonSetup(){
        binding.copyButtonFrom.setOnClickListener {
            val text = binding.inputValue.text.toString()
            copyToClipboard(text)
        }

        binding.copyButtonTo.setOnClickListener {
            val text = binding.outputValue.text.toString()
            copyToClipboard(text)
        }
    }

    private fun copyToClipboard(text: String) {
        val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("unitConverter", text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(requireContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}