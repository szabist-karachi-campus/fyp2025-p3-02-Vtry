package com.example.myapp.ui.sunglasses

import android.os.Bundle
import com.example.myapp.R
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapp.databinding.SunglassesItemBinding

class SunglassesAdapter(
    private var sunglassesList: List<Sunglasses> = emptyList(),
    private val navController: NavController?) :
    RecyclerView.Adapter<SunglassesAdapter.SunglassesViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SunglassesViewHolder {
        val itemBinding = SunglassesItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SunglassesViewHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: SunglassesViewHolder, position: Int) {
        val sunglasses = sunglassesList[position]
        holder.bind(sunglasses)
    }

    override fun getItemCount(): Int = sunglassesList.size

    fun submitList(newList: List<Sunglasses>) {
        sunglassesList = newList
        notifyDataSetChanged()
    }

    inner class SunglassesViewHolder(private val binding: SunglassesItemBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                val sunglasses = sunglassesList[adapterPosition]
                onItemClicked(sunglasses)
            }
        }

        fun bind(sunglasses: Sunglasses) {
            binding.sunglassesName.text = sunglasses.name ?: "No Name"
            // binding.sunglassesPrice.text = "$ ${sunglasses.price.toString()}"
            Glide.with(binding.root.context)
                .load(sunglasses.image ?: "default_image_url")
                .into(binding.sunglassesImage)
            // binding.sunglassesDescription.text = sunglasses.description ?: "No Description"
        }

        private fun onItemClicked(sunglasses: Sunglasses) {
            val bundle = Bundle().apply {
                putString("EXTRA_NAME", sunglasses.name)
                putDouble("EXTRA_PRICE", sunglasses.price)
                putString("EXTRA_DESCRIPTION", sunglasses.description)
                putString("EXTRA_IMAGE", sunglasses.image)
            }
//            val navController = (binding.root.context as? Fragment)?.findNavController()
            navController?.navigate(R.id.action_menSunglassesFragment_to_productDetailFragment, bundle)
        }
    }
}
