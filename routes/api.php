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
Route::middleware('auth:api')->get('/admin/dashboard', function (Request $request) {
    // Only accessible by admins
    if ($request->user()->role === 'admin') {
        return response()->json(['message' => 'Welcome to the Admin Dashboard']);
    }
    return response()->json(['message' => 'Unauthorized'], 403);
});

// Get all reviews
// Route::get('/reviews', [ReviewController::class, 'fetchReviews']);
// Submit a review
Route::post('/reviews', [ReviewController::class, 'submitReview']);


// Define an API route to fetch all products
Route::get('/products', [ProductController::class, 'index']);
