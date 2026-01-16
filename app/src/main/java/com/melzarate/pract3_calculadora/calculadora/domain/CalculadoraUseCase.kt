package com.melzarate.pract3_calculadora.calculadora.domain

import com.melzarate.pract3_calculadora.calculadora.data.CalculadoraRepository

class CalculadoraUseCase(private val repository: CalculadoraRepository) {

    fun calcular(num1: String, num2: String, operacion: String): String {
        val numero1 = num1.toDoubleOrNull() ?: 0.0
        val numero2 = num2.toDoubleOrNull() ?: 0.0

        val resultado = when(operacion) {
            "+" -> repository.sumar(numero1, numero2)
            "-" -> repository.restar(numero1, numero2)
            "*" -> repository.multiplicar(numero1, numero2)
            "/" -> repository.dividir(numero1, numero2)
            else -> 0.0
        }

        return if (resultado.isNaN()) {
            "Error"
        } else {
            resultado.toString()
        }
    }
}