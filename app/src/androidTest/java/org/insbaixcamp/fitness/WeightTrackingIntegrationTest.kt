package org.insbaixcamp.fitness

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import org.insbaixcamp.fitness.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitness.ui.theme.FitnessTheme
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC() {
        composeRule.setContent {
            FitnessTheme {
                WeightTrackingScreen(
                    pesActual = 70.0,
                    pesObjectiu = 60.0,
                    alcada = 170
                )
            }
        }

        composeRule.onNodeWithText("24.22").assertIsDisplayed()

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")

        composeRule.onNodeWithText("Guardar pes").performClick()

        composeRule.onNodeWithText("27.68").assertIsDisplayed()
    }

    @Test
    fun guardarPesNegatiu_mantePesIIMC() {
        composeRule.setContent {
            FitnessTheme {
                WeightTrackingScreen(
                    pesActual = 70.0,
                    pesObjectiu = 60.0,
                    alcada = 170
                )
            }
        }

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("-5")

        composeRule.onNodeWithText("Guardar pes").performClick()

        composeRule.onNodeWithText("70.0 Kg").assertIsDisplayed()
        composeRule.onNodeWithText("24.22").assertIsDisplayed()
    }

    @Test
    fun introduirPesSenseGuardar_mantePesIIMC() {
        composeRule.setContent {
            FitnessTheme {
                WeightTrackingScreen(
                    pesActual = 70.0,
                    pesObjectiu = 60.0,
                    alcada = 170
                )
            }
        }

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")

        composeRule.onNodeWithText("70.0 Kg").assertIsDisplayed()
        composeRule.onNodeWithText("24.22").assertIsDisplayed()
    }
}