package org.indbaixcamp.fitness.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.indbaixcamp.fitness.FintessApp
import org.indbaixcamp.fitness.tools.CalcularIMC
import org.indbaixcamp.fitness.ui.theme.FitnessTheme

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alcada: Int,
    guardar: (Double) -> Unit

) {
    var pesNou by remember { mutableStateOf(pesActual) }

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

        Text("Registre un nou pes")
        OutlinedTextField(
            value = pesNou.toString(),
            onValueChange = {pesNou = it.toDouble()},
            label = { Text("Pes actual") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            onClick = {
                guardar(pesNou)
            }) {
            Text("Guardar dades")
        }

        Text("Evolució del pes", modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp))
        Box(modifier = Modifier.fillMaxWidth().height(50.dp))
        Text("Últims registres", Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    FitnessTheme() {
        WeightTrackingScreen(
            pesActual = 75.0,
            pesObjectiu = 70.0,
            alcada = 175,
            guardar = {}
        )
    }
}