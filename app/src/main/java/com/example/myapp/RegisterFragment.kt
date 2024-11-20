package com.example.myapp.ui.register

import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.myapp.Constants
import com.example.myapp.R
import org.json.JSONObject

class RegisterFragment : Fragment() {

    private lateinit var emailAddressEditText: EditText
    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var roleSpinner: Spinner
    private lateinit var companyNameEditText: EditText
    private lateinit var registerButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.register_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views from register_fragment.xml
        emailAddressEditText = view.findViewById(R.id.email_address)
        usernameEditText = view.findViewById(R.id.username)
        passwordEditText = view.findViewById(R.id.password)
        roleSpinner = view.findViewById(R.id.role_spinner)
        companyNameEditText = view.findViewById(R.id.company_name)
        registerButton = view.findViewById(R.id.register_button)


        // Set up the role spinner item selection listener
        roleSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                if (roleSpinner.selectedItem.toString() == "Vendor") {
                    companyNameEditText.visibility = View.VISIBLE // Show the company name field
                } else {
                    companyNameEditText.visibility = View.GONE // Hide it for other roles
                    companyNameEditText.text.clear() // Clear the field when hiding
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Handle case when no item is selected if necessary
            }
        }

        // Set onClickListener for the register button
        registerButton.setOnClickListener {
            handleRegistration()
        }
    }

    private fun handleRegistration() {
        val email_address = emailAddressEditText.text.toString().trim()
        val username = usernameEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()
        val selectedRole = roleSpinner.selectedItem.toString().trim()
        val companyName = if (selectedRole == "Vendor") companyNameEditText.text.toString().trim() else null

        // Basic validation
        if (email_address.isBlank() || username.isBlank() || password.isBlank() || selectedRole.isBlank()) {
            Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Email validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email_address).matches()) {
            Toast.makeText(requireContext(), "Invalid email format", Toast.LENGTH_SHORT).show()
            return
        }

        // Username check (assuming you have an API endpoint to check existing usernames)
        // Here you can add your API call to check if the username already exists in the database
        if (usernameExists(username)) {
            Toast.makeText(requireContext(), "Username already exists", Toast.LENGTH_SHORT).show()
            return
        }

        // Password validation (e.g., minimum length, special characters)
        if (password.length < 8) {
            Toast.makeText(requireContext(), "Password must be at least 8 characters long", Toast.LENGTH_SHORT).show()
            return
        }


        // Check if company name is required
        if (selectedRole == "Vendor" && companyName.isNullOrBlank()) {
            Toast.makeText(requireContext(), "Please enter the company name", Toast.LENGTH_SHORT).show()
            return
        }

        // Updated API endpoint
        val url = Constants.BASE_URL + "register" // Laravel API endpoint
        Log.d("RegisterFragment", "Registering user: $email_address, $username, $selectedRole")
        val stringRequest = object : StringRequest(Method.POST, url,
            Response.Listener { response ->


                val jsonResponse = JSONObject(response)
                if (jsonResponse.getString("status") == "success") {
                    Toast.makeText(requireContext(), "User Registered Successfully", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
                } else {
                    Toast.makeText(requireContext(), "Registration Failed: ${jsonResponse.getString("message")}", Toast.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener { error ->
//                Log.e("RegisterFragment", "Error: ${error.message}") // Log the error message
//                if (error.networkResponse != null) {
//                    Log.e("RegisterFragment", "Status Code: ${error.networkResponse.statusCode}") // Log the status code
//                    Log.e("RegisterFragment", "Response Data: ${String(error.networkResponse.data)}") // Log the response data
//                } else {
//                    Log.e("RegisterFragment", "Network error: ${error.toString()}")
//                }
                Toast.makeText(requireContext(), "The password must be 6 characters long", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["email"] = email_address
                params["username"] = username
                params["password"] = password
                params["role"] = selectedRole
                if (selectedRole == "Vendor") {
                    params["company_name"] = companyName ?: "" // Add company name to the parameters
                }
                return params
            }
        }

        // Set a retry policy
        stringRequest.retryPolicy = DefaultRetryPolicy(
            10_000,
            DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
            DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        )

        // Add the request to the RequestQueue
        val queue = Volley.newRequestQueue(requireContext())
        queue.add(stringRequest)
    }

    private fun usernameExists(username: String): Boolean {
         return false
    }
}

