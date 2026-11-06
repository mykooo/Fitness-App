package org.indbaixcamp.fitness.tools

import kotlin.math.round

class CalcularIMC {
    companion object {
        fun calcularIMC(pes: Double, alcada: Int): Double {
            if(pes <= 0 || alcada <= 0) return 0.0

            var alcadaMetres = alcada.toDouble() / 100
            return round(pes / (alcadaMetres * alcadaMetres)*100)/100
        }
    }
}