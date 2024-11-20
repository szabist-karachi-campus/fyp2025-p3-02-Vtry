package com.example.myapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp.databinding.HomeSliderBinding

class SliderAdapter(private val images: List<Int>) : RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {
    //SliderViewHolder is an inner class that extends RecyclerView.ViewHolder.
    inner class SliderViewHolder(val binding: HomeSliderBinding) : RecyclerView.ViewHolder(binding.root)

    //onCreateViewHolder is called when the RecyclerView needs a new ViewHolder.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        val binding = HomeSliderBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        // Create and return a SliderViewHolder with the binding object that holds the views in the layout.
        return SliderViewHolder(binding)
    }

    //onBindViewHolder is called to display the data at the specified position.
    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        holder.binding.imageView1.setImageResource(images[position])
    }

    //returns the total ni. of items in the RecyclerView.
    override fun getItemCount(): Int = images.size
}
