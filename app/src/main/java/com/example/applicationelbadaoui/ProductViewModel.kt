package com.example.applicationelbadaoui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ProductViewModel : ViewModel() {

    private val _products = mutableStateListOf(
        Product("Lait", 4.0),
        Product("Pain", 1.0),
        Product("Café", 3.5)
    )

    init {
        _products.addAll(List(30) { i -> Product("Produit ${i + 1}", (i + 1) * 10.0) })
    }
    val products: List<Product> get() = _products

    var query by mutableStateOf("")
        private set

    fun onQueryChange(text: String) {
        query = text
    }

    val filtered: List<Product>
        get() = _products.filter { it.name.contains(query.trim(), ignoreCase = true) }

    fun addProduct(name: String, price: Double) {
        if (name.isNotBlank() && price > 0) _products.add(Product(name.trim(), price))
    }

    fun removeProduct(product: Product) {
        _products.remove(product)
    }

    fun updatePrice(target: Product, newPrice: Double) {
        val index = _products.indexOf(target)
        if (index != -1 && newPrice > 0) _products[index] = target.copy(price = newPrice)
    }
}