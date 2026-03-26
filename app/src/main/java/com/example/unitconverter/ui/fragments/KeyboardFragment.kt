package com.example.unitconverter.ui.fragments
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.view.children
import com.example.unitconverter.R
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.unitconverter.databinding.KeyboardFragmentBinding
import com.example.unitconverter.viewmodel.ConverterViewModel

class KeyboardFragment : Fragment(R.layout.keyboard_fragment) {

    private var _binding: KeyboardFragmentBinding? = null
    private val viewModel: ConverterViewModel by activityViewModels()
    private val binding
        get() = _binding ?: throw IllegalArgumentException("Binding for KeyboardFragmentBinding must be not null")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = KeyboardFragmentBinding.bind(view)

        for (view in binding.btnRoots.children){
            if (view is Button)
                view.setOnClickListener { handleButton(view.text.toString()) }
        }
    }

    private fun handleButton(button: String){
        when (button){
            "C" -> viewModel.onClearPressed()
            "." -> viewModel.onDotButtonPressed()
            "⌫" -> viewModel.onDeleteButtonPressed()
            else -> viewModel.onDigitButtonPressed(button)
        }
    }
}