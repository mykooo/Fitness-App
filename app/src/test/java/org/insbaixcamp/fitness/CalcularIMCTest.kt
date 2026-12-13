package org.insbaixcamp.fitness

import org.insbaixcamp.fitness.tools.CalcularIMC
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

class CalcularIMCTest {
    @Test
    fun calcularIMCPesNormal() {
        var pes = 75.0
        var alcada = 175
        var imc = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(24.49, imc, 0.1)
    }

    @Test
    fun calcularIMCPesInferiorCero() {
        var pes = -1.0
        var alcada = 175
        var imc = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, imc, 0.1)
    }

    @Test
    fun calcularIMCAlcadaInferiorCero() {
        var pes = 75.0
        var alcada = -1
        var imc = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, imc, 0.1)
    }
}