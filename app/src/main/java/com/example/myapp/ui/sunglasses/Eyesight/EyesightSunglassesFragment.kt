package com.example.myapp.ui.sunglasses.Eyesight

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapp.R
import com.example.myapp.databinding.FragmentEyesightSunglassesBinding
import com.example.myapp.databinding.SunglassesItemBinding
import com.example.myapp.ui.sunglasses.Sunglasses
import com.example.myapp.ui.sunglasses.SunglassesAdapter


class EyesightSunglassesFragment : Fragment() {

    private var _binding: FragmentEyesightSunglassesBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: EyesightSunglassesViewModel
    private lateinit var sunglassesAdapter: SunglassesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEyesightSunglassesBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[EyesightSunglassesViewModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.sunglassesRecyclerView.layoutManager = GridLayoutManager(context,2)
        sunglassesAdapter = SunglassesAdapter(navController = findNavController())
        binding.sunglassesRecyclerView.adapter = sunglassesAdapter


//        binding.sunglassesRecyclerView.apply {
//            layoutManager = LinearLayoutManager(context)
//            adapter = sunglassesAdapter
//        }


        viewModel.sunglasses.observe(viewLifecycleOwner) { sunglasses ->
            if (sunglasses != null) {
                sunglassesAdapter.submitList(sunglasses)
            } else {
                // Handle the case when data is null, e.g. show a loading state or an error message
                Toast.makeText(context, "No sunglasses available", Toast.LENGTH_SHORT).show()
            }
        }


        viewModel.error.observe(viewLifecycleOwner) { errorMessage ->
            // Handle and display error message if needed
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
        }


        // Observe filtered sunglasses list
        viewModel.filteredSunglasses.observe(viewLifecycleOwner) { filteredList ->
            sunglassesAdapter.submitList(filteredList)
        }

        // Set up Spinner listener for category selection
        binding.categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedCategory = parent.getItemAtPosition(position).toString()
                viewModel.filterSunglassesByCategory(selectedCategory)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Optional: handle case where no category is selected, if needed
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
