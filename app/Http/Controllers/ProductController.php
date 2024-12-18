<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\DB;
use App\Models\Product;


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

            // Handle image if it's Base64
            $imagePath = null;
            if ($request->has('image')) {
                $image = $request->image;

                // Check if the image is a Base64 encoded string
                if (strpos($image, 'data:image') === 0) {
                    // Extract the Base64 string and decode it
                    list($type, $data) = explode(';', $image);
                    list(, $data)      = explode(',', $data);
                    $data = base64_decode($data);

                    // Generate a unique file name
                    $fileName = uniqid() . '.png'; // Or use a different format based on the image type
                    Storage::disk('public')->put('products/' . $fileName, $data);
                    $imagePath = Storage::url('products/' . $fileName);
                } else {
                    // Handle URI (assumed URL)
                    $imagePath = $image;
                }
            }

            // Get the authenticated user's ID
            // $userId = auth()->id;  // Assuming the user is authenticated using JWT or session-based auth

            // Insert the new product with the user_id
            \DB::table('products')->insert([
                'name' => $request->name,
                'price' => $request->price,
                'description' => $request->description,
                'image' => $imagePath,
                'category' => $request->category,
                'gender' => $request->gender,
                'created_at' => now(), // Current timestamp
                'updated_at' => now(), // Current timestamp
            ]);   

            return response()->json(['status' => 'success', 'message' => 'Product created successfully'], 201);
        } catch (\Exception $e) {
            \Log::error('Product creation failed: ' . $e->getMessage());
            return response()->json(['status' => 'error', 'message' => 'Product creation failed'], 500);
        }
    }


    public function getAllProducts()
    {
        $products = Product::all();
        return response()->json($products);
    }

   
    public function updateProduct(Request $request, $id)
    {
        $product = Product::find($id);
        if ($product) {
            // Handle image if it's Base64 or URL
            $imagePath = $product->image;  // Keep the current image if no new image is provided

            if ($request->has('image')) {
                $image = $request->image;

                // Check if the image is a Base64 encoded string
                if (strpos($image, 'data:image') === 0) {
                    // Extract the Base64 string and decode it
                    list($type, $data) = explode(';', $image);
                    list(, $data)      = explode(',', $data);
                    $data = base64_decode($data);

                    // Generate a unique file name
                    $fileName = uniqid() . '.png'; // Or use a different format based on the image type
                    Storage::disk('public')->put('products/' . $fileName, $data);
                    $imagePath = Storage::url('products/' . $fileName);
                } else {
                    // Handle URI (assumed URL)
                    $imagePath = $image;
                }
            }

            $product->name = $request->input('name');
            $product->price = $request->input('price');
            $product->description = $request->input('description');
            $product->image = $imagePath;
            $product->category = $request->input('category');
            $product->gender = $request->input('gender');
            $product->save();

            return response()->json(['message' => 'Product updated successfully']);
        }

        return response()->json(['message' => 'Product not found'], 404);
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
