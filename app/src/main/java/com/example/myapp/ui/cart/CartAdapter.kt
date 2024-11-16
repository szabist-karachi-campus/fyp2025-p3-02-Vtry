// RecyclerView that displays the cart items
package com.example.myapp.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapp.databinding.CartItemBinding
import com.example.myapp.ui.sunglasses.Sunglasses


class CartAdapter(private val onDeleteClick: (Sunglasses) -> Unit): RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    private var cartItems: List<Sunglasses> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val itemBinding = CartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = cartItems.size

    fun submitList(newList: List<Sunglasses>) {
        cartItems = newList
        notifyDataSetChanged()
    }

    inner class CartViewHolder(private val binding: CartItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(sunglasses: Sunglasses) {
            binding.cartItemName.text = sunglasses.name ?: "No Name"
            binding.cartItemPrice.text = "Rs.${sunglasses.price}"
            Glide.with(binding.root.context)
                .load(sunglasses.image ?: "default_image_url")
                .into(binding.cartItemImage)


            binding.deleteItemButton.setOnClickListener {
                onDeleteClick(sunglasses)
            }
        }
    }
}
