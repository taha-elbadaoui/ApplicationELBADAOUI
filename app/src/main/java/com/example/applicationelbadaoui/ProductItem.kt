package com.example.applicationelbadaoui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

// Fiche produit réutilisable : elle reçoit le produit et les actions à exécuter.
@Composable
fun ProductItem(
    product: Product,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "${product.name} : ${product.price} MAD",
            modifier = Modifier.weight(1f).clickable(onClick = onClick)
        )
        Button(onClick = onEdit) {
            Text("Modifier")
        }
        Button(onClick = onDelete) {
            Text("Supprimer")
        }
    }
}
