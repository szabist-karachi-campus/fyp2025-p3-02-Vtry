<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\User;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\DB;
use Illuminate\Support\Facades\Log;
use Illuminate\Support\Facades\Mail;
use Illuminate\Support\Str;
use Illuminate\Support\Facades\Storage;

class AuthController extends Controller
{
    
    public function register(Request $request)
    {
        DB::beginTransaction();
        try {           
            // Validation
            $validator = Validator::make($request->all(), [
                'email' => 'required|email|unique:users',
                'username' => 'required|string|max:255',
                'address' => 'required|string|max:255',   
                'phone' => 'required|string|max:15',
                'role' => 'required|string|in:Admin,Vendor,Customer',
                'company_name' => 'required_if:role,Vendor|nullable|string|max:255',
                'description' => 'required_if:role,Vendor|nullable|string|max:500',
                'pic' => 'nullable|string',
            ]);

            if ($validator->fails()) {
                Log::error('Validation Errors: ' . json_encode($validator->errors()));
                return response()->json([
                    'status' => 'error',
                    'message' => 'Validation failed.',
                    'errors' => $validator->errors(),
                ], 400);
            }

            $imagePath = null;
            if ($request->has('pic')) {
                $image = $request->pic;

                if (strpos($image, 'data:pic') === 0) { // Check if it's Base64
                    list($type, $data) = explode(';', $image);
                    list(, $data) = explode(',', $data);
                    $data = base64_decode($data);

                    $fileName = uniqid() . '.png'; // Use unique filename
                    Storage::disk('public')->put('profile_images/' . $fileName, $data);
                    $imagePath = Storage::url('profile_images/' . $fileName);
                } else {
                    $imagePath = $image; // Use as a URL if not Base64
                }
            }

            // Initialize password and verification token
            $generatedPassword = null;
            $verificationToken = User::generateVerificationToken();

            // User Creation
            $userData = [
                'email' => $request->email,
                'username' => $request->username,
                'address' => $request->address,
                'phone' => $request->phone,
                'role' => $request->role,
                'company_name' => $request->company_name,
                'description' => $request->description,
                'pic' => $imagePath,
                'email_verification_token' => $verificationToken,
            ];

            // Generate password only for Customer
            if ($request->role !== 'Vendor') {
                $generatedPassword = Str::random(12);
                $userData['password'] = Hash::make($generatedPassword);
                $userData['email_verified_at'] = now();
            }else {
                // Set a default password (or leave it as null)
                $userData['password'] = null;
            }

            $user = User::create($userData);

            DB::commit();

            // Email logic based on role
            if ($user->role === 'Customer') {
                $verificationLink = url('/api/verify-email/' . $user->email_verification_token);
                Mail::to($user->email)->send(new \App\Mail\VerifyEmail($user, $verificationLink, $generatedPassword));
                Log::info('Verification email sent to Customer: ' . $user->email);
            } elseif ($user->role === 'Vendor') {
                Mail::to($user->email)->send(new \App\Mail\VendorApprovalNotification($user));
                Log::info('Approval email sent to Vendor: ' . $user->email);
            }

            // Response
            return response()->json([
                'status' => 'success',
                'message'=> 'User registered successfully. Please check your email.',
                'user' => [
                    'id' => $user->id,
                    'email' => $user->email,
                    'username' => $user->username,
                    'address' => $user->address,
                    'phone' => $user->phone,
                    'role' => $user->role,
                    'pic' => $imagePath,
                ],
            ], 201);
        } catch (\Exception $e) {
            DB::rollBack();
            Log::error('Registration failed: ' . $e->getMessage(), ['trace' => $e->getTraceAsString()]);

            return response()->json([
                'status' => 'error',
                'message' => 'Registration failed. Please try again later.',
            ], 500);
        }
    }

    public function checkUserExistence(Request $request)
    {
        $usernameExists = User::where('username', $request->username)->exists();
        $emailExists = User::where('email', $request->email)->exists();

        return response()->json([
            'username_exists' => $usernameExists,
            'email_exists' => $emailExists,
        ]);
    }

    public function verifyEmail($token)
    {
        $user = User::where('email_verification_token', $token)->first();

        if (!$user) {
            return response()->json(['status' => 'error', 'message' => 'Invalid or expired verification link.'], 404);
        }

        $user->email_verified_at = now();
        $user->email_verification_token = null; // Remove token once email is verified
        $user->save();

        return response()->json(['status' => 'success', 'message' => 'Email verified successfully. You can now log in.'], 200);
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

            $user = User::where('email', $request->email)->first();

            if (!$user) {
                return response()->json(['status' => 'error', 'message' => 'Incorrect email'], 401);
            }
    
            if (!Hash::check($request->password, $user->password)) {
                return response()->json(['status' => 'error', 'message' => 'Incorrect password'], 401);
            }

            Auth::login($user);

            // Generate a token for the user
            $token = $user->createToken('auth_token')->plainTextToken;

            return response()->json([
                'status' => 'success',
                'message' => 'Login successful',
                'user' => [
                    'username' => $user->username,
                    'email' => $user->email,
                    'role' => $user->role,
                    'address' => $user->address,
                    'phone' => $user->phone,
                    'pic' => $user->pic,
                ],
                'token' => $token,
            ]);
        } catch (\Exception $e) {
            \Log::error('Login failed: ' . $e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Login failed.'], 500);
        }
    }
    public function updateProfile(Request $request)
    {
        try {
            $user = Auth::user();

            // Validation
            $validator = Validator::make($request->all(), [
                'username' => 'required|string|max:255',
                'email' => 'required|email|unique:users,email,' . $user->id,
                'address' => 'required|string|max:255',
                'phone' => 'required|string|max:15',
                'password' => 'nullable|string|min:8|regex:/[A-Z]/|regex:/[a-z]/|regex:/[0-9]/|regex:/[@$!%*?&]/',
                'current_password' => 'required_with:password|string'
            ]);

            if ($validator->fails()) {
                return response()->json([
                    'status' => 'error',
                    'message' => 'Validation failed.',
                    'errors' => $validator->errors()
                ], 400);
            }

            // Check old password if new password is provided
            if ($request->filled('password')) {
                if (!Hash::check($request->current_password, $user->password)) {
                    return response()->json([
                        'status' => 'error',
                        'message' => 'Your old password is wrong. Try again.'
                    ], 400);
                }

                $user->password = Hash::make($request->password);
            }

            // Update other profile fields
            $user->username = $request->username;
            $user->email = $request->email;
            $user->address = $request->address;
            $user->phone = $request->phone;

            $user->save();

            return response()->json([
                'status' => 'success',
                'message' => 'Profile updated successfully'
            ]);
        } catch (\Exception $e) {
            \Log::error('Profile update failed: ' . $e->getMessage());
            return response()->json([
                'status' => 'error',
                'message' => 'Profile update failed.'
            ], 500);
        }
    }
}