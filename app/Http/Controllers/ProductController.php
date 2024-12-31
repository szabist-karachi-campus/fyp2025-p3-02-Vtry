<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\DB;
use App\Models\Product;
use Illuminate\Http\JsonResponse;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Log;


class ProductController extends Controller
{
    public function createProduct(Request $request)
    {
        try {
            // Validate incoming request data
            $validator = Validator::make($request->all(), [
                'name' => 'required|string|max:255',
                'price' => 'required|numeric|min:0',
                'description' => 'nullable|string',
                'image' => 'nullable|string', // URL or Base64
                'category' => 'required|string|max:100',
                'gender' => 'required|string|max:50',
            ]);
    
            if ($validator->fails()) {
                return response()->json(['status' => 'error', 'message' => $validator->errors()], 400);
            }
    
            // Get the authenticated user
            $user = Auth::user();
            
            // Handle image if it's Base64
            $imagePath = null;
            if ($request->has('image')) {
                $image = $request->image;
    
                if (strpos($image, 'data:image') === 0) {
                    list($type, $data) = explode(';', $image);
                    list(, $data) = explode(',', $data);
                    $data = base64_decode($data);
    
                    $fileName = uniqid() . '.png';
                    Storage::disk('public')->put('products/' . $fileName, $data);
                    $imagePath = Storage::url('products/' . $fileName);
                } else {
                    $imagePath = $image;
                }
            }
    
            // Insert the new product with the user_id
            \DB::table('products')->insert([
                'user_id' => $user->id,
                'name' => $request->name,
                'price' => $request->price,
                'description' => $request->description,
                'image' => $imagePath,
                'category' => $request->category,
                'gender' => $request->gender,
                'created_at' => now(),
                'updated_at' => now(),
            ]);
    
            return response()->json(['status' => 'success', 'message' => 'Product created successfully', 'user'=>$user], 201);
        } catch (\Exception $e) {
            \Log::error('Product creation failed: ' . $e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Product creation failed'], 500);
        }
    }
    

    public function getVendorProducts()
    {
        // Fetch only products belonging to the authenticated user
        // $products = Product::where('user_id', Auth::id())->paginate(10);
        $products = Product::where('user_id', Auth::id())->get();
 
        // $products = Product::all();
        return response()->json($products);
    }

    public function getCustomerProducts()
    {
        // No authentication required, so no need to filter by user_id
        $products = Product::all();

        return response()->json($products);
    }


    public function updateProduct(Request $request, $id)
    {
   
        $product = Product::find($id);
        Log::info('Authenticated user:', ['id' => Auth::id()]);

        if (!$product) {
            return response()->json(['message' => 'Product not found'], 404);
        }

        // Authorization (optional)
        if ($product->user_id !== auth()->id()) {
            return response()->json(['message' => 'Unauthorized'], 403);
        }

        // Validation
        $validatedData = $request->validate([
            'name' => 'required|string|max:255',
            'price' => 'required|numeric|min:0',
            'description' => 'required|string',
            'category' => 'required|string',
            'gender' => 'required|string',
            'image' => 'nullable|string',
        ]);

        // Handle image if provided
        $imagePath = $product->image; // Retain current image if none provided
        if ($request->has('image')) {
            $image = $request->image;

            if (strpos($image, 'data:image') === 0) {
                list($type, $data) = explode(';', $image);
                list(, $data) = explode(',', $data);
                $data = base64_decode($data);

                $fileName = uniqid() . '.png';
                Storage::disk('public')->put('products/' . $fileName, $data);
                $imagePath = Storage::url('products/' . $fileName);
            } else {
                $imagePath = $image; // Assume it's a valid URL
            }
        }

        // Update product fields
        $product->update([
            'name' => $validatedData['name'],
            'price' => $validatedData['price'],
            'description' => $validatedData['description'],
            'image' => $imagePath,
            'category' => $validatedData['category'],
            'gender' => $validatedData['gender'],
        ]);

        return response()->json(['message' => 'Product updated successfully']);
    }


    public function deleteProduct($id)
    {
        try {
            $product = DB::table('products')->where('id', $id)->delete();

            if ($product) {
                return response()->json(['status' => 'success', 'message' => 'Product deleted successfully'], 200);
            } else {
                return response()->json(['status' => 'error', 'message' => 'Product not found'], 404);
            }
        } catch (\Exception $e) {
            return response()->json(['status' => 'error', 'message' => 'Failed to delete product'], 500);
        }
    }
}

