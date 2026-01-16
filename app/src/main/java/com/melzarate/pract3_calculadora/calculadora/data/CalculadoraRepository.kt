package com.melzarate.pract3_calculadora.calculadora.data

class CalculadoraRepository {

    fun sumar(num1: Double, num2: Double): Double {
        return num1 + num2
    }

    fun restar(num1: Double, num2: Double): Double {
        return num1 - num2
    }

    fun multiplicar(num1: Double, num2: Double): Double {
        return num1 * num2
    }

    fun dividir(num1: Double, num2: Double): Double {
        return if (num2 != 0.0) {
            num1 / num2
        } else {
            Double.NaN
        }
    }
}