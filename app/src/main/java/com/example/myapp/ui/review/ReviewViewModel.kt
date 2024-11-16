package com.example.myapp.ui.review

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.myapp.Constants
import org.json.JSONArray
import org.json.JSONObject

class ReviewViewModel(application: Application) : AndroidViewModel(application) {

    private val _submissionsStatus = MutableLiveData<String>()
    val submissionsStatus: LiveData<String> get() = _submissionsStatus
    private val requestQueue = Volley.newRequestQueue(application)

    fun submitReview(name: String, message: String, rating: Float) {
//        val url = "http://192.168.68.106:81/Vtry/review.php"
        val url = Constants.BASE_URL + "reviews"
        val request = object : StringRequest(Request.Method.POST, url, { response ->
            val jsonResponse = JSONObject(response)
            val status = jsonResponse.getString("status")

            if (status == "success") {
                _submissionsStatus.value = "Review submitted successfully"
            } else {
                _submissionsStatus.value = "Failed to submit review"
            }
        }, { error ->
            _submissionsStatus.value = "Error: ${error.message}"
        }) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["name"] = name
                params["message"] = message
                params["rating"] = rating.toString()
                return params
            }
        }
        requestQueue.add(request)
    }
}
