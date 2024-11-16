//package com.example.myapp.ui.gallery
//
//import android.os.Bundle
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import androidx.fragment.app.Fragment
//import com.example.myapp.R
//import com.example.myapp.databinding.FragmentGalleryBinding
//import com.google.android.material.tabs.TabLayoutMediator
//
//class GalleryFragment : Fragment() {
//
//    private var _binding: FragmentGalleryBinding? = null
//    private val binding get() = _binding!!
//
//    private val imageList = listOf(
//        R.drawable.img1, // Add your image resources here
//        R.drawable.img2
////        R.drawable.image3,
////        R.drawable.image4
//    )
//
//    override fun onCreateView(
//        inflater: LayoutInflater,
//        container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View {
//        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
//        val root: View = binding.root
//
//        // Setup ViewPager with Adapter
//        val adapter = ViewPagerAdapter(imageList)
//        binding.viewPager.adapter = adapter
//
//        // Setup TabLayout with ViewPager
//        TabLayoutMediator(binding.indicator, binding.viewPager) { _, _ -> }.attach()
//
//        return root
//    }
//
//    override fun onDestroyView() {
//        super.onDestroyView()
//        _binding = null
//    }
//}
package com.example.myapp.ui.gallery

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapp.R
import com.example.myapp.databinding.FragmentGalleryBinding
import com.google.android.material.tabs.TabLayoutMediator
import androidx.viewpager2.widget.ViewPager2

class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    private val imageDetails = listOf(
        ImageDetail(R.drawable.img5, "Hayyan", "I am a hard-working and driven individual who isn't afraid to face a challenge. I'm passionate about my work and I know how to get the job done. I would describe myself as an open and honest person who doesn't believe in misleading other people and tries to be fair in everything I do"),
        ImageDetail(R.drawable.img6, "Sameer", "I'm a motivated, industrious person who doesn't back down from a task. I have a strong work ethic and the know-how to complete the task at hand. I consider myself to be an honest and straightforward individual that strives for fairness in whatever I do and doesn't think it's acceptable to deceive others.")
        // Add more ImageDetail objects as needed
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // Setup ViewPager with Adapter
        val adapter = ViewPagerAdapter(imageDetails.map { it.imageRes })
        binding.viewPager.adapter = adapter

        // Setup TabLayout with ViewPager
        TabLayoutMediator(binding.indicator, binding.viewPager) { _, _ -> }.attach()

        // Set initial name and description
        binding.nameText.text = imageDetails[0].name
        binding.descriptionText.text = imageDetails[0].description

        // Update name and description on page change
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val details = imageDetails[position]
                binding.nameText.text = details.name
                binding.descriptionText.text = details.description
            }
        })

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
