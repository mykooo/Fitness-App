package org.indbaixcamp.fitness.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.indbaixcamp.fitness.R
import org.insbaixcamp.fitness.ui.component.CalendariPicker
import org.insbaixcamp.fitness.ui.component.MenuDesplegable

@Composable
fun EditProfileScreen(
    nom: String,
    email: String,
    dataNaixement: Long,
    genere: String,
    alcada: Int,
    pes: Double,
    pesObjectiu: Double,
    objetiu: String,
    nivellActivitat: String,
    guardar: (String, String, Long, String, Int, Double, Double, String, String) -> Unit

) {
    var nomNou by remember { mutableStateOf(nom) }
    var emailNou by remember { mutableStateOf(email) }
    var dataNaixementNou by remember { mutableStateOf(dataNaixement) }
    var genereNou by remember { mutableStateOf(genere) }
    var alcadaNou by remember { mutableStateOf(alcada) }
    var pesNou by remember { mutableStateOf(pes) }
    var pesObjectiuNou: Double by remember { mutableStateOf(pesObjectiu) }
    var objectiuNou: String by remember { mutableStateOf(objetiu) }
    var nivellActivitatNou: String by remember { mutableStateOf(nivellActivitat) }


    var opcionsGenere = listOf("Home", "Dona", "Helicoptero")
    var opcionsObjectiu = listOf("Guanyar massa muscular", "Redueix pes", "Manté el meu pes")

    Column(){
        Row(){
            Image(painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Black),)
            Column(){
                Button(onClick = {}){Text(text = "Canviar foto") }
                Button(onClick = {}) {Text(text = "Eliminar foto") }
            }
        }

        Text(text = "Dades personals")

        OutlinedTextField(
            value = nomNou,
            onValueChange = {nomNou = it},
            label = { Text(text = "Nom complet") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )

        OutlinedTextField(
            value = emailNou,
            onValueChange = {emailNou = it},
            label = { Text(text = "Email") },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )

        CalendariPicker(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementNou,
            onDateSelected = { dataNaixementNou = it },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
        )

        MenuDesplegable(
            label = "Genere",
            opcions = opcionsGenere,
            valorSeleccionat = genereNou,
            onValorSeleccionat = { genereNou = it },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )

        Text(text = "Dades físiques")
        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = alcadaNou.toString(),
                onValueChange = {alcadaNou = it.toInt()},
                label = { Text(text = "Alçada") },
            )

            OutlinedTextField(
                value = pesNou.toString(),
                onValueChange = {pesNou = it.toDouble()},
                label = { Text(text = "Pes actual") },
            )

            OutlinedTextField(
                value = pesObjectiuNou.toString(),
                onValueChange = {pesObjectiuNou = it.toDouble()},
                label = { Text(text = "Objectiu de pes") },
            )
        }

        Text(
            text = "Objectiu Principal",
            modifier = Modifier.padding(top = 16.dp, start = 8.dp)
        )
        MenuDesplegable(
            label = "",
            opcions = opcionsObjectiu,
            valorSeleccionat = objectiuNou,
            onValorSeleccionat = { objectiuNou = it },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
        )
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            onClick = {
                guardar(
                    nomNou,
                    emailNou,
                    dataNaixementNou,
                    genereNou,
                    alcadaNou,
                    pesNou,
                    pesObjectiuNou,
                    objectiuNou,
                    nivellActivitatNou
                )
            }) {
            Text("Guardar dades")
        }

    }
}