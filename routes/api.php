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

// Get all reviews
// Route::get('/reviews', [ReviewController::class, 'fetchReviews']);
// Submit a review
Route::post('/reviews', [ReviewController::class, 'submitReview']);

//Products
// Route::apiResource('products', ProductController::class);
// Define an API route to fetch all products
Route::get('/products', [ProductController::class, 'index']);
