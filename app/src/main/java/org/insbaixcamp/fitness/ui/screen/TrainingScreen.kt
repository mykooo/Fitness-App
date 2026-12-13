package org.insbaixcamp.fitness.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.insbaixcamp.fitness.model.Exercise
import org.insbaixcamp.fitness.ui.components.ExerciseItem
import org.insbaixcamp.fitness.ui.theme.FitnessTheme
import org.insbaixcamp.fitness.ui.vm.TrainingViewModel

@Composable
fun TrainingScreen (
    viewModel: TrainingViewModel = viewModel()) {

    var exercises by remember { mutableStateOf<List<Exercise>>(emptyList()) }
    var exercisesTmp by remember { mutableStateOf<List<Exercise>>(emptyList()) }
    var cercaTmp by remember { mutableStateOf("") }
    exercises = viewModel.exercises.filter {
        it.name.contains(cercaTmp, ignoreCase = true)
    }

    val listState = rememberLazyListState()
    val nearEnd by remember(listState, viewModel) {
        derivedStateOf {
            val last = listState.layoutInfo.visibleItemsInfo
                .lastOrNull()?.index ?: -1
            val total = viewModel.exercises.size
            total > 0 && last >= 0 && last >= total - 6
        }
    }

    LaunchedEffect(nearEnd, viewModel.exercises.size,
        viewModel.isLoading, viewModel.error) {
        if (nearEnd && !viewModel.isLoading && viewModel.error == null) {
            viewModel.loadMore()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        OutlinedTextField(
            label = { Text("Cerca") },
            value = "",
            onValueChange = { cercaTmp = it },
            modifier = Modifier.fillMaxWidth()
        )

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciseItem(exercise)
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun TrainingScreenPreview() {

    FitnessTheme {
        TrainingScreen(TrainingViewModel())
    }
}