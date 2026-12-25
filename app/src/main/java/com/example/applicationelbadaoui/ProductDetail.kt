package com.example.applicationelbadaoui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductDetail(product: Product, onBack: () -> Unit) {
    Column(modifier = Modifier.padding(50.dp)) {
        Text("Détail du produit")
        Text("Nom : ${product.name}")
        Text("Prix : ${product.price} DH")

        Button(onClick = onBack) {
            Text("Retour")
        }
    }
}