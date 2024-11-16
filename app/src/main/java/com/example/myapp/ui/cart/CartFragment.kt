//display the cart items and allows user to place an order
package com.example.myapp.ui.cart

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapp.R
import com.example.myapp.databinding.FragmentCartBinding
import com.example.myapp.ui.payment.PaymentFragment
import com.example.myapp.ui.sunglasses.Sunglasses
import com.google.android.material.snackbar.Snackbar

class CartFragment : Fragment() {
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private val cartViewModel: CartViewModel by activityViewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        cartAdapter = CartAdapter { sunglasses ->
            cartViewModel.removeItem(sunglasses)
        }

        binding.cartRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }

        // Observe the cart items from the ViewModel
        cartViewModel.cartItems.observe(viewLifecycleOwner, Observer { cartItems ->
            if (cartItems != null && cartItems.isNotEmpty()) {
//                Log.d("CartFragment", "Cart Items: $cartItems")
                cartAdapter.submitList(cartItems)
                updateTotalPrice(cartItems)
            }else {
//                Log.d("CartFragment", "Cart is empty")
                cartAdapter.submitList(emptyList()) // Clear the RecyclerView
                updateTotalPrice(emptyList()) // Clear the total price if the cart is empty
            }
        })

//        binding.placeOrderButton.setOnClickListener {
//            val orderPlaced = cartViewModel.placeOrder()
//            if (orderPlaced) {
//                Snackbar.make(binding.root, "Proceed to Payment!", 500).show() // 500ms duration
//                val totalPrice = cartViewModel.cartItems.value?.sumOf { it.price } ?: 0.0 // Calculate total price
//                Log.d("CartFragment", "Total Price for Payment: $totalPrice")
//                val paymentFragment = PaymentFragment.newInstance(totalPrice) // Create PaymentFragment instance with total price
//                paymentFragment.show(parentFragmentManager, "PaymentFragment")
//            } else {
//                Snackbar.make(binding.root, "Cart is empty. Add items before placing an order.", 500).show() // 500ms duration
//            }
//        }

        binding.placeOrderButton.setOnClickListener {
            val cartItems = cartViewModel.cartItems.value.orEmpty()
            if (cartItems.isNotEmpty()) {
                val totalPrice = cartItems.sumOf { it.price }
                val paymentFragment = PaymentFragment.newInstance(totalPrice)
                paymentFragment.show(parentFragmentManager, "PaymentDialog")
            } else {
                Snackbar.make(binding.root, "Cart is empty. Add items before placing an order.", Snackbar.LENGTH_SHORT).show()
            }
        }
    }


    private fun updateTotalPrice(cartItems: List<Sunglasses>) {
        val totalPrice = cartItems.sumOf { it.price }
        binding.totalPrice.text = "Total: Rs.%.2f".format(totalPrice)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}