package org.indbaixcamp.fitness.tools

import kotlin.math.round

class CalcularIMC {
    companion object {
        fun calcularIMC(pes: Double, alcada: Int): Double {
            var alcadaMetres = alcada.toDouble() / 100
            return (pes / (alcadaMetres * alcadaMetres)*100)/100
        }
    }
}