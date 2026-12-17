package fi.oamk.bmi.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
        private set

    var weight by mutableStateOf("")
        private set

    val bmi: Double
        get() {
            val h = height.toDoubleOrNull() ?: 0.0
            val w = weight.toDoubleOrNull() ?: 0.0

            return if (h > 0 && w > 0) {
                w / (h * h)
            } else {
                0.0
            }
        }

    fun updateHeight(value: String) {
        height = value
    }

    fun updateWeight(value: String) {
        weight = value
    }
}