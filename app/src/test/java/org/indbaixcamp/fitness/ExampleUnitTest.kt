package org.indbaixcamp.fitness

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
import org.indbaixcamp.fitness.ui.screen.calcularEdat

class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        val edat = calcularEdat("16/10/1999")
        assertTrue("Edat should be greater than 0, got $edat", edat > 0)
    }
}