package com.example.applicationelbadaoui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(viewModel: CounterViewModel = viewModel()) {
    Column(modifier = Modifier.padding(50.dp)) {
        Text("Compteur : ${viewModel.count}")

        Button(onClick = { viewModel.increment() }) {
            Text("Incrémenter")
        }
        Button(onClick = { viewModel.decrement() }) {
            Text("Décrémenter")
        }
        Button(onClick = { viewModel.reset() }) {
            Text("Réinitialiser")
        }
    }
}