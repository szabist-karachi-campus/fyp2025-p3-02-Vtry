package com.example.myapp.ui.sunglasses.Women


import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.myapp.ui.sunglasses.Sunglasses
import com.example.myapp.ui.sunglasses.SunglassesApi

class WomenSunglassesViewmodel(application: Application) : AndroidViewModel(application) {

    private val sunglassesApi = SunglassesApi(application)

    private val _sunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
    val sunglasses: LiveData<List<Sunglasses>> = _sunglasses

//    private val _filteredSunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
//    val filteredSunglasses: LiveData<List<Sunglasses>> = _filteredSunglasses

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        fetchSunglasses()
    }

    private fun fetchSunglasses() {
        sunglassesApi.getSunglasses(object : SunglassesApi.ApiCallback {
            override fun onSuccess(sunglassesList: List<Sunglasses>) {
                _sunglasses.value = sunglassesList.filter { it.gender == "women" }
            }

            override fun onError(errorMessage: String) {
                Log.e("WomenSunglassesViewModel", "Error fetching sunglasses: $errorMessage")
                _error.value = errorMessage
            }
        })
    }

//    fun filterSunglassesByCategory(category: String) {
//        val currentList = _sunglasses.value ?: emptyList()
//        _filteredSunglasses.value = when (category) {
//            "All" -> currentList
//            "Sunglasses" -> currentList.filter { it.category == "sunglasses" }
//            "Caps" -> currentList.filter { it.category == "cap" }
//            else -> emptyList()
//        }
//    }
}
