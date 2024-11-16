package com.example.myapp.ui.sunglasses

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import androidx.lifecycle.ViewModelProvider
import com.example.myapp.databinding.SunglassesDetailFragmentBinding
import com.example.myapp.ui.cart.CartViewModel
import com.google.android.material.snackbar.Snackbar


class ProductDetailFragment : Fragment(){

    private var _binding: SunglassesDetailFragmentBinding? = null
    private val binding get() = _binding!!
    private lateinit var cartViewModel: CartViewModel
    private val CAMERA_REQUEST_CODE = 100

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = SunglassesDetailFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        cartViewModel = ViewModelProvider(requireActivity()).get(CartViewModel::class.java)

        val name = arguments?.getString("EXTRA_NAME")
        val price = arguments?.getDouble("EXTRA_PRICE")
        val description = arguments?.getString("EXTRA_DESCRIPTION")
        val image = arguments?.getString("EXTRA_IMAGE")
        val gender = arguments?.getString("EXTRA_GENDER")

        binding.sunglassesName.text = name
        binding.sunglassesPrice.text = "Rs. $price"
        binding.sunglassesDescription.text = description
        Glide.with(this)
            .load(image ?: "default_image_url")
            .into(binding.sunglassesImage)

        binding.cameraButton.setOnClickListener {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(requireActivity(),
                    arrayOf(Manifest.permission.CAMERA), CAMERA_REQUEST_CODE)
            } else {
                openCamera()
            }
        }

        binding.orderButton.setOnClickListener {
            handleOrder(name, price, description, image, gender)
        }
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
            startActivityForResult(intent, CAMERA_REQUEST_CODE)
        } else {
            Toast.makeText(requireContext(), "No camera app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun handleOrder(name: String?, price: Double?, description: String?, image: String?, gender: String?, category: String? = null) {
        val sunglasses = Sunglasses(name, price ?: 0.0, description, image, gender, category)
        cartViewModel.addToCart(sunglasses)

        view?.let {
            Snackbar.make(it, "Added to cart: $name", Snackbar.LENGTH_SHORT)
                .setDuration(500)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
