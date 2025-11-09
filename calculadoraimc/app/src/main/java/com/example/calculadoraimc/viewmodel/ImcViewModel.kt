package com.example.calculadoraimc.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculadoraimc.model.ImcResult

class ImcViewModel : ViewModel() {

    var peso = mutableStateOf("")
    var altura = mutableStateOf("")
    var resultado = mutableStateOf(ImcResult())

    fun calcularImc() {
        if (peso.value.isBlank() || altura.value.isBlank()) {
            resultado.value = ImcResult(0.0, "Por favor ingresa todos los datos", 0xFFFFCDD2)
            return
        }

        val pesoNum = peso.value.toDoubleOrNull()
        val alturaNum = altura.value.toDoubleOrNull()

        if (pesoNum == null || alturaNum == null || alturaNum <= 0) {
            resultado.value = ImcResult(0.0, "Datos inválidos", 0xFFFFCDD2)
            return
        }

        val alturaMetros = alturaNum / 100
        val imcCalculado = pesoNum / (alturaMetros * alturaMetros)

        val (clasificacion, color) = when {
            imcCalculado < 18.5 -> "Bajo peso" to 0xFFBBDEFB
            imcCalculado < 25.0 -> "Peso normal" to 0xFFC8E6C9
            imcCalculado < 30.0 -> "Sobrepeso" to 0xFFFFF9C4
            else -> "Obesidad" to 0xFFFFCDD2
        }

        resultado.value = ImcResult(
            imc = String.format("%.2f", imcCalculado).toDouble(),
            clasificacion = clasificacion,
            color = color
        )
    }

    fun limpiarCampos() {
        peso.value = ""
        altura.value = ""
        resultado.value = ImcResult()
    }
}
