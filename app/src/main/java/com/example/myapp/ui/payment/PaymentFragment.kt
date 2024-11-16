//package com.example.myapp.ui.payment
//
//import android.Manifest
//import android.content.Intent
//import android.content.pm.PackageManager
//import android.location.Location
//import android.net.Uri
//import android.os.Bundle
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.RadioGroup
//import androidx.appcompat.app.AlertDialog
//import androidx.core.app.ActivityCompat
//import androidx.fragment.app.DialogFragment
//import androidx.fragment.app.activityViewModels
//import com.example.myapp.R
//import com.example.myapp.databinding.FragmentPaymentBinding
//import com.example.myapp.ui.cart.CartViewModel
//import com.google.android.gms.location.FusedLocationProviderClient
//import com.google.android.gms.location.LocationServices
//import com.google.android.material.snackbar.Snackbar
//
//
//class PaymentFragment : DialogFragment() {
//    private var _binding: FragmentPaymentBinding? = null
//    private val binding get() = _binding ?: throw IllegalStateException("Binding should be initialized")
//    private var totalPrice: Double = 0.0 // Variable to hold the total price
//    private val cartViewModel: CartViewModel by activityViewModels() // Get CartViewModel
//
//    // Declare the FusedLocationProviderClient
//    private lateinit var fusedLocationClient: FusedLocationProviderClient
//
//    companion object {
//        private const val ARG_TOTAL_PRICE = "total_price"
//        private const val LOCATION_REQUEST_CODE = 1001 // Request code for location
//
//        // Factory method to create an instance of PaymentFragment with total price
//        fun newInstance(totalPrice: Double): PaymentFragment {
//            val fragment = PaymentFragment()
//            val args = Bundle().apply {
//                putDouble(ARG_TOTAL_PRICE, totalPrice)
//            }
//            fragment.arguments = args
//            return fragment
//        }
//    }
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
//        // Retrieve the total price from the arguments
//        arguments?.let {
//            totalPrice = it.getDouble(ARG_TOTAL_PRICE, 0.0)
//        }
//    }
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View {
//        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
//        return binding.root
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//        updateTotalPrice() // This should display the total price correctly
//
//        //Add logic for credit card payment
//        binding.paymentMethodGroup.setOnCheckedChangeListener { group: RadioGroup, checkedId: Int ->
//            when (checkedId) {
//                R.id.paymentCardOption -> {
//                    // Show card payment fields
//                    binding.cardPaymentLayout.visibility = View.VISIBLE
//                }
//                R.id.paymentCodOption -> {
//                    // Hide card payment fields
//                    binding.cardPaymentLayout.visibility = View.GONE
//                }
//            }
//        }
//
//        // Add your logic for handling payment here
//        binding.confirmPaymentButton.setOnClickListener {
//            // Handle the payment confirmation logic here
//
//            // Clear the cart after confirming the payment
//            cartViewModel.clearCart()
//            Snackbar.make(binding.root, "Payment Successful!", Snackbar.LENGTH_SHORT).show()
//            dismiss() // Dismiss the dialog after payment confirmation
//        }
//
//        binding.selectLocationButton.setOnClickListener {
//            showLocationDialog()
//        }
//    }
//
//    private fun showLocationDialog() {
//        // Create an AlertDialog for sharing options
//        val options = arrayOf("Share Current Location", "Share Live Location")
//
//        val builder = AlertDialog.Builder(requireContext())
//        builder.setTitle("Select Location Sharing Option")
//            .setItems(options) { dialog, which ->
//                when (which) {
//                    0 -> shareCurrentLocation()
//                    1 -> shareLiveLocation() // Placeholder: For future implementation
//                }
//            }
//            .setNegativeButton("Cancel", null)
//            .show()
//    }
//
//    private fun shareCurrentLocation() {
//        // Check if location permissions are granted
//        if (ActivityCompat.checkSelfPermission(
//                requireContext(),
//                Manifest.permission.ACCESS_FINE_LOCATION
//            ) != PackageManager.PERMISSION_GRANTED
//        ) {
//            ActivityCompat.requestPermissions(
//                requireActivity(),
//                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
//                LOCATION_REQUEST_CODE
//            )
//        } else {
//            getCurrentLocation()
//        }
//    }
//
//    private fun getCurrentLocation() {
//        // Check if the fine location permission is granted
//        if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
//            // Permissions are granted, safe to call fusedLocationClient.lastLocation
//            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
//                if (location != null) {
//                    val latitude = location.latitude
//                    val longitude = location.longitude
//                    openMapAtLocation(latitude, longitude)
//                } else {
//                    Snackbar.make(
//                        binding.root,
//                        "Unable to get current location.",
//                        Snackbar.LENGTH_SHORT
//                    ).show()
//                }
//            }.addOnFailureListener {
//                Snackbar.make(binding.root, "Failed to get location.", Snackbar.LENGTH_SHORT).show()
//            }
//        }
//    }
//
//    private fun shareLiveLocation() {
//        // Placeholder method for future implementation
//        // This would require a backend for real-time location tracking
//        Snackbar.make(binding.root, "Live location feature not implemented yet!", Snackbar.LENGTH_SHORT).show()
//    }
//
//    private fun openMapAtLocation(latitude: Double, longitude: Double) {
//        // Open Google Maps with a marker at the user's location
//        val gmmIntentUri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude")
//        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
//        mapIntent.setPackage("com.google.android.apps.maps")
//
//        if (mapIntent.resolveActivity(requireActivity().packageManager) != null) {
//            startActivity(mapIntent)
//        } else {
//            Snackbar.make(binding.root, "Google Maps app not found!", Snackbar.LENGTH_SHORT).show()
//        }
//    }
//
//
//    private fun updateTotalPrice() {
//        binding.totalPaymentPrice.text = "Total: $%.2f".format(totalPrice)
//    }
//
//    override fun onDestroyView() {
//        super.onDestroyView()
//        _binding = null // Clear the binding reference
//    }
//
//    override fun onRequestPermissionsResult(
//        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
//    ) {
//        if (requestCode == LOCATION_REQUEST_CODE && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//            getCurrentLocation()
//        } else {
//            Snackbar.make(binding.root, "Location permission required.", Snackbar.LENGTH_SHORT).show()
//        }
//    }
//}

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

