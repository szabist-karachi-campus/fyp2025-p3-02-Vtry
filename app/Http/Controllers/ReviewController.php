<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Review; 

class ReviewController extends Controller
{
    public function submitReview(Request $request)
    {
        // Validate the request data
        $request->validate([
            'name' => 'required|string|max:255',
            'message' => 'required|string',
            'rating' => 'required|numeric|min:1|max:5',
        ]);

        // Create a new review
        $review = new Review();
        $review->name = $request->input('name');
        $review->message = $request->input('message');
        $review->rating = $request->input('rating');
        $review->save();

        // Return a response
        return response()->json(['status' => 'success']);
    }

    public function fetchReviews(){
        $reviews = Review::inRandomOrder()->limit(3)->get();
        return response()->json(['status' => 'success', 'data' => $reviews]);
    }
}
