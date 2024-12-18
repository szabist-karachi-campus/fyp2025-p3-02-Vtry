<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\User;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\Auth;

class AuthController extends Controller
{
    public function register(Request $request)
    {
        try {
            // Validate the request
            $validator = Validator::make($request->all(), [
                'email' => 'required|email|unique:users',
                'username' => 'required|string|max:255',
                'password' => 'required|string|min:8|regex:/[A-Z]/|regex:/[a-z]/|regex:/[0-9]/|regex:/[@$!%*?&]/',
                'role' => 'required|string',
                'company_name' => 'nullable|string|max:255'
            ]);

            if ($validator->fails()) {
                return response()->json(['status' => 'error', 'message' => $validator->errors()], 400);
            }

            // Create the user
            $user = User::create([
                'email' => $request->email,
                'username' => $request->username,
                'password' => Hash::make($request->password),
                'role' => $request->role,
                'company_name' => $request->company_name
            ]);

            return response()->json(['status' => 'success', 'message' => 'User registered successfully']);
        } catch (\Exception $e) {
            // Log and return a detailed error response
            \Log::error('Registration failed: '.$e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Registration failed.'], 500);
        }
    }

    public function login(Request $request)
    {
        try {
            // Validate login request
            $validator = Validator::make($request->all(), [
                'email' => 'required|email',
                'password' => 'required|string|min:8',
            ]);

            if ($validator->fails()) {
                return response()->json(['status' => 'error', 'message' => $validator->errors()], 400);
            }

            // Attempt to authenticate
            $credentials = $request->only('email', 'password');

            if (!Auth::attempt($credentials)) {
                return response()->json(['status' => 'error', 'message' => 'Invalid email or password'], 401);
            }

            $user = Auth::user();
            // Prepare user data for response
            $userData = [
                'username' => $user->username,
                'email' => $user->email,
                'role' => $user->role,
            ];
            // Check if the logged-in user is admin
            if ($user->role === 'admin') {
                return response()->json(['status' => 'success', 'message' => 'Admin login successful', 'user' => $user]);
            }
            return response()->json(['status' => 'success', 'message' => 'Login successful', 'user' => $user]);
        } catch (\Exception $e) {
            \Log::error('Login failed: '.$e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Login failed.'], 500);
        }
    }

    public function updateProfile(Request $request)
    {
        try {
            // Validate input
            $validator = Validator::make($request->all(), [
                'email' => 'required|email|unique:users,email,' . $request->username . ',username',
                'password' => 'required|string|min:8|regex:/[A-Z]/|regex:/[a-z]/|regex:/[0-9]/|regex:/[@$!%*?&]/',
            ]);
    
            if ($validator->fails()) {
                return response()->json(['status' => 'error', 'message' => $validator->errors()], 400);
            }
    
            // Find user by username
            $user = User::where('username', $request->username)->first();
           
            $user->email = $request->email;
            $user->password = Hash::make($request->password);
            $user->save();
    
            return response()->json(['status' => 'success', 'message' => 'Profile updated successfully']);
        } catch (\Exception $e) {
            \Log::error('Profile update failed: ' . $e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Profile update failed.'], 500);
        }
    }  
}
