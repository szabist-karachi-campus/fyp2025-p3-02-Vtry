package com.example.myapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.myapp.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.appBarMain.toolbar)

        setupFab()
        setupNavigation()
        updateNavigationHeader() // Update the header with user data

        navController.addOnDestinationChangedListener { _, destination, _ ->
            updateUIForDestination(destination.id)
            vendorupdateUIForDestination(destination.id)
        }
    }

    private fun setupFab() {
        binding.appBarMain.fab.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:") // Only email apps should handle this
            }
            try {
                startActivity(Intent.createChooser(intent, "Send email..."))
            } catch (ex: android.content.ActivityNotFoundException) {
                Snackbar.make(binding.root, "No email clients installed.", Snackbar.LENGTH_LONG).show()
            }
        }
    }

    private fun setupNavigation() {
        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        navController = findNavController(R.id.nav_host_fragment_content_main)

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_gallery, R.id.nav_men_sunglasses,
                R.id.nav_women_sunglasses, R.id.nav_kids_sunglasses,
                R.id.nav_review
            ), drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
    }

    private fun updateNavigationHeader() {
        val navView: NavigationView = binding.navView
        val headerView = navView.getHeaderView(0)
        val usernameTextView: TextView = headerView.findViewById(R.id.textViewName)
        val emailTextView: TextView = headerView.findViewById(R.id.textViewEmail)

        // Assuming the username and email are stored in SharedPreferences after login
        val sharedPrefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val username = sharedPrefs.getString("username", "")
        val email = sharedPrefs.getString("email", "")

        usernameTextView.text = username
        emailTextView.text = email
    }

    private fun updateUIForDestination(destinationId: Int) {
        val navView: NavigationView = binding.navView
        when (destinationId) {
            R.id.loginFragment, R.id.registerFragment, R.id.adminHomePageFragment -> {
//                Log.d("NavigationDebug", "Hiding navigation for specific fragments.")
                binding.appBarMain.fab.visibility = View.GONE
                supportActionBar?.setDisplayHomeAsUpEnabled(false)
                binding.navView.visibility = View.GONE // Hide customer navigation

                // Lock drawer for specific fragments
                lockDrawerForSpecificFragments(destinationId)
            }
            else -> {
                binding.appBarMain.fab.visibility = View.VISIBLE
                supportActionBar?.setDisplayHomeAsUpEnabled(true)
                binding.navView.visibility = View.VISIBLE // Show customer navigation

                // Set customer menu for NavigationView
                navView.menu.clear()
                navView.inflateMenu(R.menu.activity_main_drawer)
                unlockDrawer()

                updateNavigationHeader()
            }
        }
        invalidateOptionsMenu()
    }

    private fun vendorupdateUIForDestination(destinationId: Int) {
        val navView: NavigationView = binding.navView
        when (destinationId) {
            R.id.vendorHomePageFragment -> {
                binding.appBarMain.fab.visibility = View.GONE
                supportActionBar?.setDisplayHomeAsUpEnabled(false)
                binding.navView.visibility = View.VISIBLE // Show vendor navigation

                // Set vendor menu for NavigationView
                navView.menu.clear()
                navView.inflateMenu(R.menu.vendor_main_drawer)

                updateNavigationHeader()
            }
        }
        invalidateOptionsMenu()
    }

    private fun lockDrawerForSpecificFragments(destinationId: Int) {
        if (destinationId in listOf(R.id.cartFragment, R.id.productDetailFragment, R.id.loginFragment, R.id.registerFragment, R.id.adminHomePageFragment)) {
            binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
        } else {
            unlockDrawer()
        }
    }

    private fun unlockDrawer() {
        binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onPrepareOptionsMenu(menu: Menu): Boolean {
        val currentFragmentId = navController.currentDestination?.id
        menu.findItem(R.id.action_cart).isVisible = currentFragmentId !in listOf(
            R.id.loginFragment,
            R.id.registerFragment,
            R.id.adminHomePageFragment,
            R.id.vendorHomePageFragment
        )
        menu.findItem(R.id.action_logout).isVisible = currentFragmentId !in listOf(
            R.id.loginFragment,
            R.id.registerFragment
        )
        return super.onPrepareOptionsMenu(menu)
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_cart -> {
                navController.navigate(R.id.cartFragment)
                true
            }
            R.id.action_settings -> {
                startActivity(Intent(android.provider.Settings.ACTION_SETTINGS))
                true
            }
            R.id.action_logout -> {
                handleLogout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun handleLogout() {
        val navOptions = NavOptions.Builder()
            .setPopUpTo(R.id.nav_home, true) // Clear back stack
            .build()
        navController.navigate(R.id.loginFragment, null, navOptions)
    }

    override fun onBackPressed() {
        if (navController.currentDestination?.id == R.id.nav_home) {
            moveTaskToBack(true) // Move the app to the background
        } else {
            super.onBackPressed() // Handle back press normally
        }
    }
}


