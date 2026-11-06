package org.indbaixcamp.fitness.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.indbaixcamp.fitness.tools.CalcularIMC

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alcada: Int,
) {
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(top = 16.dp)) {
            Card(Modifier.weight(1f).padding(8.dp)) {
                Text("Pes Actual")
                Text("$pesActual kg")
            }

            Card(Modifier.weight(1f).padding(8.dp)) {
                Text("Pes Objectiu")
                Text("$pesObjectiu kg")
            }

            Card(Modifier.weight(1f).padding(8.dp)) {
                Text("IMC")
                var imc = CalcularIMC.calcularIMC(pesActual, alcada)
                Text("$imc")
            }
        }
    }
}