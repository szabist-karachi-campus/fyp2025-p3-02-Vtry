package com.example.myapp.ui.sunglasses

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.example.myapp.Constants
import org.json.JSONException

class SunglassesApi(private val context: Context) {

    interface ApiCallback {
        fun onSuccess(sunglassesList: List<Sunglasses>)
        fun onError(errorMessage: String)
    }

    fun getSunglasses(callback: ApiCallback) {
        val url = Constants.BASE_URL + "products"

        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    val sunglassesList = mutableListOf<Sunglasses>()
                    for (i in 0 until response.length()) {
                        val jsonObject = response.getJSONObject(i)
                        val sunglasses = Sunglasses(
                            name = jsonObject.optString("name"),
                            price = jsonObject.optDouble("price"),
                            description = jsonObject.optString("description"),
                            image = jsonObject.optString("image"),
                            gender = jsonObject.optString("gender"),
                            category = jsonObject.optString("category")
                        )
                        sunglassesList.add(sunglasses)
                    }
                    callback.onSuccess(sunglassesList)
                } catch (e: JSONException) {
                    callback.onError("Error parsing data: ${e.message}")
                }
            },
            { error ->
                callback.onError("Error fetching sunglasses: ${error.message}")
            }
        )

        // Add request to the request queue
        Volley.newRequestQueue(context).add(request)
    }
}




//
//import okhttp3.OkHttpClient
//import okhttp3.logging.HttpLoggingInterceptor
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//import retrofit2.http.GET
//
//interface SunglassesApi {
//    @GET("products") // Ensure this matches your API endpoint
//    suspend fun getSunglasses(): List<Sunglasses>
//}
//
//object RetrofitInstance {
//    private val logging = HttpLoggingInterceptor().apply {
//        level = HttpLoggingInterceptor.Level.BODY
//    }
//
//    private val client = OkHttpClient.Builder()
//        .addInterceptor(logging)
//        .build()
//
//    private val retrofit by lazy {
//        Retrofit.Builder()
//            .baseUrl("http://192.168.68.105:3000/")
////            .baseUrl("http://192.168.68.103:81/Vtry/products.php")
//            .client(client)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//    }
//
//    val sunglassesApi: SunglassesApi by lazy {
//        retrofit.create(SunglassesApi::class.java)
//    }
//}
