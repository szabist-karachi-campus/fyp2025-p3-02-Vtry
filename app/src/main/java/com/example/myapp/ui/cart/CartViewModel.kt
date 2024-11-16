package com.example.myapp.ui.cart

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.ui.sunglasses.Sunglasses

class CartViewModel : ViewModel() {
    private val _cartItems = MutableLiveData<List<Sunglasses>>(emptyList())
    val cartItems: LiveData<List<Sunglasses>> get() = _cartItems

    fun addToCart(sunglasses: Sunglasses) {
        _cartItems.value = _cartItems.value?.toMutableList()?.apply {
            add(sunglasses)
        } ?: listOf(sunglasses)
    }

    fun removeItem(item: Sunglasses) {
        _cartItems.value = _cartItems.value?.toMutableList()?.apply {
            remove(item)
        } ?: emptyList()

        // Explicitly trigger LiveData update for the empty state
        if (_cartItems.value.isNullOrEmpty()) {
            _cartItems.value = emptyList()
        }
    }

    fun placeOrder(): Boolean {
        val items = _cartItems.value.orEmpty()
        return if (items.isNotEmpty()) {
            // Clear the cart after placing the order
            _cartItems.value = emptyList()
            true // Return true to indicate the order was successful
        } else {
            false // Return false if the cart was empty
        }
    }

    // Add this method to clear the cart
    fun clearCart() {
        _cartItems.value = emptyList() // Clear the cart items
    }

}