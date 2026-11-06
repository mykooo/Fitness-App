package org.indbaixcamp.fitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.indbaixcamp.fitness.ui.screen.EditProfileScreen
import org.indbaixcamp.fitness.ui.screen.ProfileScreen
import org.indbaixcamp.fitness.ui.theme.FitnessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FintessApp(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FintessApp(modifier: Modifier = Modifier) {
    var nom: String by remember { mutableStateOf("Laia Soler") }
    var email: String by remember { mutableStateOf("laia.soler@example.com") }
    var dataNaixement: Long by remember { mutableStateOf(915148800000L) }
    var genere: String by remember { mutableStateOf("Dona") }
    var alcada: Int by remember { mutableStateOf(170) }
    var pes: Double by remember { mutableStateOf(60.0) }
    var pesObjectiu: Double by remember { mutableStateOf(70.0) }
    var objetiu: String by remember { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat: String by remember { mutableStateOf("Moderat") }
    var editant: Boolean by remember { mutableStateOf(false) }

    if (editant) {
        EditProfileScreen(
            nom,
            email,
            dataNaixement,
            genere,
            alcada,
            pes,
            pesObjectiu,
            objetiu,
            nivellActivitat,
            { nomN, emailN, dataNaixementN, genereN, alcadaN, pesN, pesObjectiuN, objectiuN, nivellActivitatN ->
                nom = nomN
                email = emailN
                dataNaixement = dataNaixementN
                genere = genereN
                alcada = alcadaN
                pes = pesN
                pesObjectiu = pesObjectiuN
                objetiu = objectiuN
                nivellActivitat = nivellActivitatN
                editant = false
            })
    } else {
        ProfileScreen(
            nom, email, dataNaixement, genere, alcada,
            pes, objetiu, nivellActivitat,
            { editant = true })
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessPreview() {
    FitnessTheme {
        FintessApp()
    }
}