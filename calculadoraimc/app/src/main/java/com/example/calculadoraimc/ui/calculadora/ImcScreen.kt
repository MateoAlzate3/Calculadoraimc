package com.example.calculadoraimc.ui.calculadora

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(imcViewModel: ImcViewModel = viewModel()) {

    val peso = imcViewModel.peso.value
    val altura = imcViewModel.altura.value
    val resultado = imcViewModel.resultado.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "CALCULADORA DE IMC",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { newValue ->
                if (newValue.all { it.isDigit() || it == '.' }) {
                    imcViewModel.peso.value = newValue
                }
            },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = { newValue ->
                if (newValue.all { it.isDigit() || it == '.' }) {
                    imcViewModel.altura.value = newValue
                }
            },
            label = { Text("Altura (cm)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { imcViewModel.calcularImc() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Calcular")
            }

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedButton(
                onClick = { imcViewModel.limpiarCampos() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Limpiar")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (resultado.imc > 0 || resultado.clasificacion.isNotBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(resultado.color))
                    .padding(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (resultado.imc > 0) {
                        Text("Tu IMC es: ${resultado.imc}")
                    }
                    Text("Clasificación: ${resultado.clasificacion}")
                }
            }
        }
    }
}
