<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Order;
use Illuminate\Support\Facades\Log;
use Illuminate\Support\Facades\Auth;


class OrderController extends Controller
{

    public function store(Request $request)
    {
        Log::info('Order store API hit', ['request' => $request->all()]);
        $validated = $request->validate([
            // 'user_id' => 'required|integer|exists:users,id',
            'total_price' => 'required|numeric|min:0.1',
            'payment_method' => 'required|string|in:COD,card',
            'product_id' => 'required|integer|exists:products,id',
            'order_status' => 'required|string',
            'payment_status' => 'required|string',
            'delivery_address' => 'required|string|max:255',
        ]);
        
        $userId = Auth::id();
        log::info($userId);

        $order = Order::create([
            'user_id' => $userId,
            'product_id' => $request->product_id,
            'total_price' => $request->total_price,
            'payment_method' => $request->payment_method,
            'payment_status' => $request->payment_status,
            'order_status' => $request->order_status,
            'delivery_address' => $request->delivery_address, 
            // 'order_date' => now(),
        ]);

        return response()->json([
            'status' => 'success',
            'message' => 'Order placed successfully',
            'order' => $order
        ]);
    }


    public function getVendorOrders()
    {
        // Log::info('Order view API hit');
        // $user = Auth::user();
        // Log::info($user);
        
        // // Eager load the related product data
        // $orders = Order::where('user_id', $user->id)->with('product')->get();
        // Log::info($orders);

        
        log::info('Order view API hit');
        $user = Auth::user();
        Log::info($user);

        // Eager load the related product data and filter by user_id in the product table
        $orders = Order::whereHas('product', function($query) use ($user) {
            // Check if the user_id in the product table matches the authenticated user's id
            $query->where('user_id', $user->id);
        })
        ->with('product')  // Eager load the product relationship
        ->get();

        Log::info($orders);

        // Map orders to include product name
        return response()->json([
            'status' => 'success',
            'orders' => $orders->map(function ($order) {
                return [
                    'id' => $order->id,
                    'product_name' => $order->product->name ?? 'N/A',  // Safely access the product name
                    'total_price' => $order->total_price,
                    'payment_method' => $order->payment_method,
                    'payment_status' => $order->payment_status,
                    'order_status' => $order->order_status,
                    // 'order_date' => $order->order_date,
                ];
            }),
        ]);
    }
}
