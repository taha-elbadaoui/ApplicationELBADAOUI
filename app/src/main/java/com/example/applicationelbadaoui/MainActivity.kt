package com.example.applicationelbadaoui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.clickable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ProductApp() }
    }
}

data class Product(val name: String, val price: Double)

@Composable
fun ProductList(
    viewModel: ProductViewModel = viewModel(),
    onProductClick: (Product) -> Unit
) {
    val products = viewModel.products
    val filtered = viewModel.filtered
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<Product?>(null) }
    var newPrice by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(top = 50.dp, start = 15.dp, end = 15.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nom du produit") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Prix (MAD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = {
            val p = price.toDoubleOrNull()
            if (name.isNotBlank() && p != null && p > 0) {
                viewModel.addProduct(name, p)
                name = ""
                price = ""
            }
        }) {
            Text("Ajouter")
        }

        Text("Nombre de produits : ${products.size}")

        OutlinedTextField(
            value = viewModel.query,
            onValueChange = { viewModel.onQueryChange(it) },
            label = { Text("Rechercher un produit") },
            modifier = Modifier.fillMaxWidth()
        )
        if (filtered.isEmpty()) {
            Text("Aucun produit ne correspond")
        }
        val selected = editing
        if (selected != null) {
            Text("Modifier : ${selected.name}")
            OutlinedTextField(
                value = newPrice,
                onValueChange = { newPrice = it },
                label = { Text("Nouveau prix (MAD)") },
                modifier = Modifier.fillMaxWidth()
            )
            Row {
                Button(onClick = {
                    val p = newPrice.toDoubleOrNull()
                    if (p != null && p > 0) {
                        viewModel.updatePrice(selected, p)
                        editing = null
                    }
                }) {
                    Text("Enregistrer")
                }
                Button(onClick = { editing = null }) {
                    Text("Annuler")
                }
            }
        }

        LazyColumn {
            items(filtered) { product ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${product.name} : ${product.price} MAD",
                        modifier = Modifier.weight(1f).clickable { onProductClick(product) }
                    )
                    Button(onClick = {
                        editing = product
                        newPrice = product.price.toString()
                    }) {
                        Text("Modifier")
                    }
                    Button(onClick = { viewModel.removeProduct(product) }) {
                        Text("Supprimer")
                    }
                }
            }
        }
    }
}

@Composable
fun ProductApp(viewModel: ProductViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "products") {
        composable("products") {
            ProductList(
                viewModel = viewModel,
                onProductClick = { product ->
                    navController.navigate("product/${product.name}")
                }
            )
        }
        composable("product/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            val product = viewModel.products.find { it.name == name }
            if (product != null) {
                ProductDetail(
                    product = product,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
