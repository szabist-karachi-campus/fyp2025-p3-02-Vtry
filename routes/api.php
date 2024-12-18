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

//Login and Register
Route::post('/register', [AuthController::class, 'register']);
Route::post('/login', [AuthController::class, 'login']);

// Admin-specific routes (only for admin users)
Route::middleware('auth')->get('/admin/dashboard', function (Request $request) {
    // Only accessible by admins
    if ($request->user()->role === 'admin') {
        return response()->json(['message' => 'Welcome to the Admin Dashboard']);
    }
    return response()->json(['message' => 'Unauthorized'], 403);
});

// Add the update-profile route
Route::post('/update_profile', [AuthController::class, 'updateProfile']);

// Get all reviews
// Route::get('/reviews', [ReviewController::class, 'fetchReviews']);
// Submit a review
Route::post('/reviews', [ReviewController::class, 'submitReview']);

// Create product (ensure the user is authenticated)
Route::post('/create-product', [ProductController::class, 'createProduct']);
Route::delete('/delete-product/{id}', [ProductController::class, 'deleteProduct']);
Route::put('/update-product/{id}', [ProductController::class, 'updateProduct']);
Route::get('/products', [ProductController::class, 'getAllProducts']);

// Route::middleware('auth')->group(function () {
//     Route::post('/create-product', [ProductController::class, 'createProduct']);
//     Route::get('/products', [ProductController::class, 'getAllProducts']);
// });
