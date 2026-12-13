package com.example.viikkotehtava5

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() {
            return heightInput.toFloatOrNull() ?: 0.0f
        }

    private val weight: Int
        get() {
            return weightInput.toIntOrNull() ?: 0
        }

    val bmi: String
        get() {
            val bmi = if (weight > 0 && height > 0)
                weight / (height * height) else 0.0f

            val formatter = DecimalFormat("0.00")
            return formatter.format(bmi)
        }
}