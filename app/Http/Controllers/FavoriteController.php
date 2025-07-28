<?php

namespace App\Http\Controllers;

use App\Models\Favorite;
use Illuminate\Http\Request;

class FavoriteController extends Controller
{
    public function toggle(Request $request)
    {
        $user = $request->user(); // get authenticated user
        $productId = $request->input('product_id');

        $favorite = Favorite::where('user_id', $user->id)
            ->where('product_id', $productId)
            ->first();

        if ($favorite) {
            $favorite->delete();
            return response()->json(['status' => 'removed']);
        } else {
            Favorite::create([
                'user_id' => $user->id,
                'product_id' => $productId,
            ]);
            return response()->json(['status' => 'added']);
        }
    }

    public function list(Request $request)
    {
        $favorites = $request->user()->favorites()->get(); // gets full product list
        return response()->json($favorites);
    }

}
