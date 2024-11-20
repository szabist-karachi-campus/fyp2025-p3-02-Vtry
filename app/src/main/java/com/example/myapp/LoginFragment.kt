package com.example.myapp.ui.login

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.myapp.Constants
import com.example.myapp.R
import org.json.JSONObject

class LoginFragment : Fragment() {

    private lateinit var emailAddressEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var registerButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.login_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views
        emailAddressEditText = view.findViewById(R.id.email_address)
        passwordEditText = view.findViewById(R.id.password)
        loginButton = view.findViewById(R.id.login_button)
        registerButton = view.findViewById(R.id.register_button)

        // Set button listeners
        loginButton.setOnClickListener {
            handleLogin()
        }

        registerButton.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }
    }

    private fun handleLogin() {
        val email = emailAddressEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()

        // Basic validation
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Email format validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(requireContext(), "Invalid email format", Toast.LENGTH_SHORT).show()
            return
        }

        val url = Constants.BASE_URL + "login" // Laravel API endpoint
        val stringRequest = object : StringRequest(Method.POST, url,
            Response.Listener { response ->
                try {
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.getString("status") == "success") {
                        val user = jsonResponse.getJSONObject("user")
                        val role = user.getString("role")
                        val username = user.getString("username")
                        val userEmail = user.getString("email")

                        // Save user data in SharedPreferences
                        saveUserData(username, userEmail, role)

//                        saveUserRole(role)
                        navigateBasedOnRole(role)
                        Toast.makeText(requireContext(), "Login Successful", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(requireContext(), "Login Failed: ${jsonResponse.getString("message")}", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
//                    Log.e("LoginFragment", "Error parsing JSON response: ${e.message}")
                    Toast.makeText(requireContext(), "An error occurred", Toast.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener { error ->
                Toast.makeText(requireContext(), "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf(
                    "email" to email,
                    "password" to password
                )
            }
        }

        // Set retry policy
        stringRequest.retryPolicy = DefaultRetryPolicy(
//            DefaultRetryPolicy.DEFAULT_TIMEOUT_MS,
//            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            10_000, //10,000 milliseconds
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        // Add the request to the RequestQueue
        val queue = Volley.newRequestQueue(requireContext())
        queue.add(stringRequest)
    }

    private fun saveUserData(username: String, email: String, role: String) {
        val sharedPreferences = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        sharedPreferences.edit().apply {
            putString("username", username)
            putString("email", email)
            putString("user_type", role) // Save the role
            apply()
        }
    }

    private fun navigateBasedOnRole(role: String) {
        val navOptions = NavOptions.Builder()
            .setPopUpTo(R.id.loginFragment, true)
            .build()

        when (role) {
            "Customer" -> findNavController().navigate(R.id.action_loginFragment_to_nav_Home, null, navOptions)
            "Vendor" -> findNavController().navigate(R.id.action_loginFragment_to_vendorHomePageFragment, null, navOptions)
             "Admin" -> findNavController().navigate(R.id.action_loginFragment_to_adminHomePageFragment)
            else -> Toast.makeText(requireContext(), "Unknown role: $role", Toast.LENGTH_SHORT).show()
        }
    }
}
