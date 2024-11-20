package com.example.myapp.ui.home

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.myapp.R
import com.example.myapp.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var homeViewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        // Initialize the ViewModel(UI) and FragmentHomeBinding to reference the views in the layout.
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        setupIconClicks()
        setupViewPagers()
        animateNumbers()

//        fetchReviews()

        return root
    }

    //icons leading to product pages
    private fun setupIconClicks() {
        binding.icon1.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_menSunglassesFragment)
        }
        binding.icon2.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_womenSunglassesFragment)
        }
        binding.icon3.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_kidsSunglassesFragment)
        }
    }

    private fun setupViewPagers() {
        // Observe image data from ViewModel and set it to the ViewPager
        homeViewModel.images.observe(viewLifecycleOwner) { images ->
            binding.viewPager1.adapter = SliderAdapter(images)
        }
    }

    //Animation starting with zero and ending with the numbers mentioned in HomeViewmodel
    fun animateNumbers() {
        homeViewModel.experienceYears.observe(viewLifecycleOwner) { experience ->
            animateTextView(0, experience, binding.boxExperience, "+ Years")
        }
        homeViewModel.productCount.observe(viewLifecycleOwner) { products ->
            animateTextView(0, products, binding.boxProducts, "+ Products")
        }
        homeViewModel.employeeCount.observe(viewLifecycleOwner) { employees ->
            animateTextView(0, employees, binding.boxEmployees, "+ Employees")
        }
        homeViewModel.branchCount.observe(viewLifecycleOwner) { branches ->
            animateTextView(0, branches, binding.boxBranches, " New Warehouses Opening soon!")
        }
    }

    //handles the animation of the numbers.
    private fun animateTextView(start: Int, end: Int, textView: TextView, suffix: String) {
        //ValueAnimator.ofInt() to animate the numbers in the TextView.
        val animator = ValueAnimator.ofInt(start, end)
        animator.duration = 2000
        animator.addUpdateListener { animation ->
            textView.text = "${animation.animatedValue}${suffix}"
        }
        animator.start()
    }

    //ensuring view binding is properly cleared when the view is destroyed.
    //preventing memory leaks!
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    //When the fragment is resumed,it ensures animations are triggered
    // when user navigates back to the fragment.
    override fun onResume() {
        super.onResume()
        animateNumbers() // Call your animation function here
    }
}
