package com.example.myapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.R

class HomeViewModel : ViewModel() {

    // List of images for the view pager
    private val _images = MutableLiveData<List<Int>>()
    val images: LiveData<List<Int>> get() = _images

    // Numbers for the animated TextViews
    private val _experienceYears = MutableLiveData(10)
    val experienceYears: LiveData<Int> get() = _experienceYears

    private val _productCount = MutableLiveData(500)
    val productCount: LiveData<Int> get() = _productCount

    private val _employeeCount = MutableLiveData(200)
    val employeeCount: LiveData<Int> get() = _employeeCount

    private val _branchCount = MutableLiveData(3)
    val branchCount: LiveData<Int> get() = _branchCount

    init {
        // Set your image resources here
        _images.value = listOf(R.drawable.img1, R.drawable.img2, R.drawable.img3, R.drawable.img4)
    }
}
