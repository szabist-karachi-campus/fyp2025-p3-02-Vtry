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
use App\Http\Controllers\ForgotPasswordController;
use App\Http\Controllers\OrderController;
use App\Http\Controllers\ContactController;
use App\Http\Controllers\FavoriteController;


//Login and Register
Route::post('/register', [AuthController::class, 'register']);
Route::post('/check_user_existence', [AuthController::class, 'checkUserExistence']);
Route::get('/verify-email/{token}', [AuthController::class, 'verifyEmail']);
Route::post('/vendors/{vendorId}/action', [VendorController::class, 'approveVendor']);
Route::post('/vendor/{id}/reject', [VendorController::class, 'rejectVendor']);
Route::post('/login', [AuthController::class, 'login']);

//forgot password
Route::post('/forgot-password', [ForgotPasswordController::class, 'sendOTP']);
Route::post('/verify-otp', [ForgotPasswordController::class, 'resetPassword']);

// Add the update-profile route
Route::middleware('auth:sanctum')->post('/update_profile', [AuthController::class, 'updateProfile']);

// Get all reviews
Route::get('/reviews', [ReviewController::class, 'fetchReviews']);
// Submit a review
Route::post('/reviews', [ReviewController::class, 'submitReview']);

// vendor route (ensure the user is authenticated)
Route::middleware('auth:sanctum')->group(function () {
    Route::post('/create-product', [ProductController::class, 'createProduct']);
    Route::get('/products', [ProductController::class, 'getVendorProducts']);
    Route::delete('/delete-product/{id}', [ProductController::class, 'deleteProduct']);
    Route::put('/update-product/{id}', [ProductController::class, 'updateProduct']);
    Route::post('/orders/store', [OrderController::class, 'store']);
    Route::get('/vendor/orders', [OrderController::class, 'getVendorOrders']);
    
});

//customer route
Route::get('/product', [ProductController::class, 'getCustomerProducts']);
//vendor route in admin
Route::get('/vendor', [VendorController::class, 'getVendors']);

//company
Route::get('/vendor-brands', [VendorController::class, 'getVendorBrands']);

//contact
Route::post('/contact', [ContactController::class, 'submit']);

//favourite
Route::middleware('auth:sanctum')->post('/favorites/toggle', [FavoriteController::class, 'toggle']);
Route::middleware('auth:sanctum')->get('/favorites', [FavoriteController::class, 'list']);

