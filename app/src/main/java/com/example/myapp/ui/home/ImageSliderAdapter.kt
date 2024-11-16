package com.example.myapp.ui.home;

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapp.databinding.ItemSliderBinding

class ImageSliderAdapter(private val images: List<Int>) : RecyclerView.Adapter<ImageSliderAdapter.ImageSliderViewHolder>() {

 inner class ImageSliderViewHolder(val binding: ItemSliderBinding) : RecyclerView.ViewHolder(binding.root)

 override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageSliderViewHolder {
  val binding = ItemSliderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
  return ImageSliderViewHolder(binding)
 }

 override fun onBindViewHolder(holder: ImageSliderViewHolder, position: Int) {
  Glide.with(holder.itemView.context)
   .load(images[position])
   .into(holder.binding.imageView)
 }

 override fun getItemCount(): Int {
  return images.size
 }
}
