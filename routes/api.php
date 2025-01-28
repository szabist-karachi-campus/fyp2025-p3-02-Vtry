<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
|
| Here is where you can register API routes for your application. These
| routes are loaded by the RouteServiceProvider within a group which
| is assigned the "api" middleware group. Enjoy building your API!
|
*/

use App\Http\Controllers\AuthController;
use App\Http\Controllers\ReviewController;
use App\Http\Controllers\ProductController;
use App\Http\Controllers\VendorController;

//Login and Register
Route::post('/register', [AuthController::class, 'register']);
Route::post('/check_user_existence', [AuthController::class, 'checkUserExistence']);
Route::get('/verify-email/{token}', [AuthController::class, 'verifyEmail']);
Route::post('/vendors/{vendorId}/action', [VendorController::class, 'approveVendor']);
Route::post('/login', [AuthController::class, 'login']);


// Admin-specific routes (only for admin users)
// Route::middleware('auth')->get('/admin/dashboard', function (Request $request) {
//     // Only accessible by admins
//     if ($request->user()->role === 'admin') {
//         return response()->json(['message' => 'Welcome to the Admin Dashboard']);
//     }
//     return response()->json(['message' => 'Unauthorized'], 403);
// });

// Add the update-profile route
Route::middleware('auth:sanctum')->post('/update_profile', [AuthController::class, 'updateProfile']);

// Get all reviews
// Route::get('/reviews', [ReviewController::class, 'fetchReviews']);
// Submit a review
Route::post('/reviews', [ReviewController::class, 'submitReview']);

// vendor route (ensure the user is authenticated)
Route::middleware('auth:sanctum')->group(function () {
    Route::post('/create-product', [ProductController::class, 'createProduct']);
    Route::get('/products', [ProductController::class, 'getVendorProducts']);
    Route::delete('/delete-product/{id}', [ProductController::class, 'deleteProduct']);
    Route::put('/update-product/{id}', [ProductController::class, 'updateProduct']);
});

//customer route
Route::get('/product', [ProductController::class, 'getCustomerProducts']);
//vendor route in admin
Route::get('/vendor', [VendorController::class, 'getVendors']);

