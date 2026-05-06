package com.example.lenskartapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lenskartapp.data.DataSource
import com.example.lenskartapp.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CartItem(
    val product: Product,
    val quantity: Int = 1
)

class ShopViewModel : ViewModel() {

    val products = DataSource.products
    val categories = DataSource.categories

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _cartItems = MutableStateFlow<Map<Int, CartItem>>(emptyMap())
    val cartItems: StateFlow<Map<Int, CartItem>> = _cartItems.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _wishlist = MutableStateFlow<Set<Int>>(emptySet())
    val wishlist: StateFlow<Set<Int>> = _wishlist.asStateFlow()

    val filteredProducts: List<Product>
        get() {
            val query = _searchQuery.value.lowercase()
            val category = _selectedCategory.value
            return products.filter { product ->
                (category == "All" || product.category == category) &&
                (query.isEmpty() || product.name.lowercase().contains(query) ||
                 product.frameShape.lowercase().contains(query))
            }
        }

    val cartItemCount: Int
        get() = _cartItems.value.values.sumOf { it.quantity }

    val cartTotal: Double
        get() = _cartItems.value.values.sumOf { it.product.price * it.quantity }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableMap()
        val existing = current[product.id]
        current[product.id] = if (existing != null) {
            existing.copy(quantity = existing.quantity + 1)
        } else {
            CartItem(product)
        }
        _cartItems.value = current
    }

    fun removeFromCart(product: Product) {
        val current = _cartItems.value.toMutableMap()
        val existing = current[product.id] ?: return
        if (existing.quantity > 1) {
            current[product.id] = existing.copy(quantity = existing.quantity - 1)
        } else {
            current.remove(product.id)
        }
        _cartItems.value = current
    }

    fun removeAllFromCart(product: Product) {
        val current = _cartItems.value.toMutableMap()
        current.remove(product.id)
        _cartItems.value = current
    }

    fun clearCart() {
        _cartItems.value = emptyMap()
    }

    fun toggleWishlist(productId: Int) {
        val current = _wishlist.value.toMutableSet()
        if (current.contains(productId)) {
            current.remove(productId)
        } else {
            current.add(productId)
        }
        _wishlist.value = current
    }

    fun isInWishlist(productId: Int): Boolean {
        return _wishlist.value.contains(productId)
    }

    fun getQuantityInCart(productId: Int): Int {
        return _cartItems.value[productId]?.quantity ?: 0
    }
}
