package com.example.myapp.ui.map

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.R
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions


class MapActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var mMap: GoogleMap
    private var selectedLocation: LatLng? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        mMap.setOnMapClickListener { latLng ->
            selectedLocation = latLng
            mMap.clear() // Clear previous markers
            mMap.addMarker(MarkerOptions().position(latLng).title("Selected Location"))
        }

        // Enable the user’s current location
        mMap.isMyLocationEnabled = true
    }

    override fun onBackPressed() {
        if (selectedLocation != null) {
            val resultIntent = Intent().apply {
                putExtra("latitude", selectedLocation!!.latitude)
                putExtra("longitude", selectedLocation!!.longitude)
            }
            setResult(RESULT_OK, resultIntent)
        }
        super.onBackPressed()
    }
}
