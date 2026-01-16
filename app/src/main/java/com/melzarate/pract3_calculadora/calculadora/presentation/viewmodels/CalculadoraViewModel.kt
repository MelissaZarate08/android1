package com.melzarate.pract3_calculadora.calculadora.presentation.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.melzarate.pract3_calculadora.calculadora.data.CalculadoraRepository
import com.melzarate.pract3_calculadora.calculadora.domain.CalculadoraUseCase

class CalculadoraViewModel : ViewModel() {

    private val repository = CalculadoraRepository()
    private val useCase = CalculadoraUseCase(repository)

    var displayText = mutableStateOf("0")
    private var numeroActual = ""
    private var operacionActual = ""
    private var primerNumero = ""
    private var debeReemplazar = false

    fun agregarNumero(numero: String) {
        if (debeReemplazar || displayText.value == "0") {
            displayText.value = numero
            numeroActual = numero
            debeReemplazar = false
        } else {
            numeroActual += numero
            displayText.value = numeroActual
        }
    }

    fun agregarOperacion(operacion: String) {
        if (primerNumero.isNotEmpty() && numeroActual.isNotEmpty()) {
            calcularResultado()
        }

        primerNumero = if (numeroActual.isNotEmpty()) {
            numeroActual
        } else {
            displayText.value
        }

        operacionActual = operacion
        numeroActual = ""
        debeReemplazar = true

        val simbolo = when(operacion) {
            "+" -> "+"
            "-" -> "−"
            "*" -> "×"
            "/" -> "÷"
            else -> operacion
        }
        displayText.value = "$primerNumero $simbolo"
    }

    fun calcularResultado() {
        if (primerNumero.isEmpty() || numeroActual.isEmpty() || operacionActual.isEmpty()) {
            return
        }

        val resultado = useCase.calcular(primerNumero, numeroActual, operacionActual)

        displayText.value = if (resultado == "Error") {
            "Error"
        } else {
            val num = resultado.toDoubleOrNull()
            if (num != null && num % 1.0 == 0.0) {
                num.toInt().toString()
            } else {
                String.format("%.2f", num)
            }
        }

        primerNumero = displayText.value
        numeroActual = ""
        operacionActual = ""
        debeReemplazar = true
    }

    fun limpiar() {
        displayText.value = "0"
        numeroActual = ""
        operacionActual = ""
        primerNumero = ""
        debeReemplazar = false
    }
}