package com.example.myapp.ui.review

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.myapp.databinding.FragmentReviewBinding
import com.google.android.material.snackbar.Snackbar

class ReviewFragment : Fragment() {

    private var _binding: FragmentReviewBinding? = null
    private val binding get() = _binding!!
    private lateinit var reviewViewModel: ReviewViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment and set up ViewModel
        _binding = FragmentReviewBinding.inflate(inflater, container, false)
        reviewViewModel = ViewModelProvider(this).get(ReviewViewModel::class.java)

        // Set up click listener for submit button
        binding.submitButton.setOnClickListener { view ->
            val rating = binding.ratingBar.rating
            val name = binding.nameInput.text.toString().trim()
            val message = binding.messageInput.text.toString().trim()

            // Validate input fields
            if (name.isEmpty() || message.isEmpty() || rating == 0f) {
                Snackbar.make(view, "All fields are required", Snackbar.LENGTH_LONG).show()
            } else {
                // Submit review through ViewModel
                reviewViewModel.submitReview(name, message, rating)
                Snackbar.make(binding.root, "Review submitted successfully", Snackbar.LENGTH_LONG).show()

                // Clear input fields after successful submission
                binding.nameInput.text?.clear()
                binding.messageInput.text?.clear()
                binding.ratingBar.rating = 0f
            }
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
