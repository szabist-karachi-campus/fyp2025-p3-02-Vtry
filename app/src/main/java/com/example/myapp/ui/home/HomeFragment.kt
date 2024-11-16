package com.example.myapp.ui.home

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.example.myapp.R
import com.example.myapp.databinding.FragmentHomeBinding
import org.json.JSONArray
import org.json.JSONObject

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var homeViewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        setupIconClicks()
        setupViewPagers()
        animateNumbers()

//        fetchReviews()

        return root
    }

    private fun setupIconClicks() {
        binding.icon1.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_menSunglassesFragment)
        }
        binding.icon2.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_womenSunglassesFragment)
        }
        binding.icon3.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_eyesightSunglassesFragment)
        }
    }

    private fun setupViewPagers() {
        // Observe image data from ViewModel
        homeViewModel.images.observe(viewLifecycleOwner) { images ->
            binding.viewPager1.adapter = SliderAdapter(images)
        }
    }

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

    private fun animateTextView(start: Int, end: Int, textView: TextView, suffix: String) {
        val animator = ValueAnimator.ofInt(start, end)
        animator.duration = 2000
        animator.addUpdateListener { animation ->
            textView.text = "${animation.animatedValue}${suffix}"
        }
        animator.start()
    }

//    private fun fetchReviews() {
//        val url = "http://192.168.68.106:81/Vtry/review.php" // Update with your server address
////        val url = "http://192.168.68.101:8000/api/review"
//        val queue = Volley.newRequestQueue(requireContext())
//        val jsonArrayRequest = JsonArrayRequest(
//            Request.Method.GET, url, null,
//            { response ->
//                displayReviews(response) // Display reviews
//            },
//            { error ->
//                // Handle error
//                error.printStackTrace()
//                Toast.makeText(requireContext(), "Error: ${error.message}", Toast.LENGTH_SHORT).show()
//
//            }
//        )
//        queue.add(jsonArrayRequest)
//    }

    private fun displayReviews(reviews: JSONArray) {
        for (i in 0 until reviews.length()) {
            val review: JSONObject = reviews.getJSONObject(i)
            val name = review.getString("name")
            val message = review.getString("message")
            val rating = review.getInt("rating")

            val reviewLayout = LinearLayout(requireContext())
            reviewLayout.orientation = LinearLayout.VERTICAL

            val nameTextView = TextView(requireContext())
            nameTextView.text = "$name"
            reviewLayout.addView(nameTextView)

            val messageTextView = TextView(requireContext())
            messageTextView.text = "$message"
            reviewLayout.addView(messageTextView)

            // Star Rating Layout
            val starLayout = LinearLayout(requireContext())
            starLayout.orientation = LinearLayout.HORIZONTAL

            // Loop to add stars
            for (starIndex in 1..5) {
                val starImageView = ImageView(requireContext())
                if (starIndex <= rating) {
                    starImageView.setImageResource(R.drawable.baseline_star_24) // Filled star
                } else {
                    starImageView.setImageResource(R.drawable.baseline_star_outline_24) // Empty star
                }
                starLayout.addView(starImageView)
            }

            // Add the star layout to the review layout
            reviewLayout.addView(starLayout)

            // Add review layout to the container
            binding.reviewContainer.addView(reviewLayout) // Make sure you have a LinearLayout in your XML to hold reviews
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onResume() {
        super.onResume()
        animateNumbers() // Call your animation function here
    }
}
