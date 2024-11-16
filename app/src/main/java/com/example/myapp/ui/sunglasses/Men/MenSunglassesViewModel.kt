package com.example.myapp.ui.sunglasses.Men
//
//import android.util.Log
//import androidx.lifecycle.LiveData
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.myapp.ui.sunglasses.RetrofitInstance
//import com.example.myapp.ui.sunglasses.Sunglasses
//import kotlinx.coroutines.launch
//
//class MenSunglassesViewModel : ViewModel() {
//    private val _sunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
//    val sunglasses: LiveData<List<Sunglasses>> = _sunglasses
//
//    private val _filteredSunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
//    val filteredSunglasses: LiveData<List<Sunglasses>> = _filteredSunglasses
//
//    private val _error = MutableLiveData<String>()
//    val error: LiveData<String> = _error
//
//    init {
//        fetchSunglasses()
//    }
//
//    private fun fetchSunglasses(){
//        viewModelScope.launch {
//            try {
//                val allSunglasses = RetrofitInstance.sunglassesApi.getSunglasses()
//                _sunglasses.value = allSunglasses.filter { it.gender == "men" }
//            } catch (e: Exception) {
//                // Handle error
//                Log.e("MenSunglassesViewModel", "Error fetching sunglasses", e)
//                _error.value = "Error fetching sunglasses: ${e.message}"
//            }
//        }
//    }
//
//    fun filterSunglassesByCategory(category: String) {
//        val currentList = _sunglasses.value ?: emptyList()
//        _filteredSunglasses.value = when (category) {
//            "All" -> currentList  // Show all items if "All" is selected
//            "Sunglasses" -> currentList.filter { it.category == "sunglasses" }
//            "Caps" -> currentList.filter { it.category == "cap" }
//            else -> emptyList() // Handle any unexpected category
//        }
//    }
//}

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.myapp.ui.sunglasses.Sunglasses
import com.example.myapp.ui.sunglasses.SunglassesApi

class MenSunglassesViewModel(application: Application) : AndroidViewModel(application) {

    private val sunglassesApi = SunglassesApi(application)

    private val _sunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
    val sunglasses: LiveData<List<Sunglasses>> = _sunglasses

    private val _filteredSunglasses = MutableLiveData<List<Sunglasses>>(emptyList())
    val filteredSunglasses: LiveData<List<Sunglasses>> = _filteredSunglasses

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        fetchSunglasses()
    }

    private fun fetchSunglasses() {
        sunglassesApi.getSunglasses(object : SunglassesApi.ApiCallback {
            override fun onSuccess(sunglassesList: List<Sunglasses>) {
                _sunglasses.value = sunglassesList.filter { it.gender == "men" }
            }

            override fun onError(errorMessage: String) {
                Log.e("MenSunglassesViewModel", "Error fetching sunglasses: $errorMessage")
                _error.value = errorMessage
            }
        })
    }

    fun filterSunglassesByCategory(category: String) {
        val currentList = _sunglasses.value ?: emptyList()
        _filteredSunglasses.value = when (category) {
            "All" -> currentList
            "Sunglasses" -> currentList.filter { it.category == "sunglasses" }
            "Caps" -> currentList.filter { it.category == "cap" }
            else -> emptyList()
        }
    }
}
