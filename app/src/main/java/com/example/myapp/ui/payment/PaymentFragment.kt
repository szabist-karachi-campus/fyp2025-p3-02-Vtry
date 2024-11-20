package com.example.myapp.ui.payment

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.RadioGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.example.myapp.R
import com.example.myapp.databinding.FragmentPaymentBinding
import com.example.myapp.ui.cart.CartViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.material.snackbar.Snackbar

class PaymentFragment : DialogFragment(){
    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding ?: throw IllegalStateException("Binding should be initialized")
    private var totalPrice: Double = 0.0
    private val cartViewModel: CartViewModel by activityViewModels()

    private lateinit var fusedLocationClient: FusedLocationProviderClient

    companion object {
        private const val ARG_TOTAL_PRICE = "total_price"
        private const val LOCATION_REQUEST_CODE = 1001

        fun newInstance(totalPrice: Double): PaymentFragment {
            val fragment = PaymentFragment()
            val args = Bundle().apply {
                putDouble(ARG_TOTAL_PRICE, totalPrice)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        arguments?.let {
            totalPrice = it.getDouble(ARG_TOTAL_PRICE, 0.0)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateTotalPrice()

        binding.paymentMethodGroup.setOnCheckedChangeListener { group: RadioGroup, checkedId: Int ->
            when (checkedId) {
                R.id.paymentCardOption -> binding.cardPaymentLayout.visibility = View.VISIBLE
                R.id.paymentCodOption -> binding.cardPaymentLayout.visibility = View.GONE
            }
        }

        binding.confirmPaymentButton.setOnClickListener {
            cartViewModel.clearCart()
            showSuccessDialog()
        }
    }

    private fun showSuccessDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Payment Successful")
            .setMessage("Your payment has been successfully processed.")
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                dismiss() // Close the PaymentFragment
            }
            .show()
    }

    private fun updateTotalPrice() {
        binding.totalPaymentPrice.text = "Total: $%.2f".format(totalPrice)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

