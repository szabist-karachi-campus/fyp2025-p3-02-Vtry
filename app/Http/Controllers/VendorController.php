<?php

namespace App\Http\Controllers;

use App\Models\User;
use Illuminate\Http\Request;

class VendorController extends Controller
{
    /**
     * Fetch vendors (users with the 'vendor' role)
     *
     * @return \Illuminate\Http\JsonResponse
     */
    public function getVendors()
    {
        // Fetch vendors from the database (users with the role 'vendor')
        $vendors = User::where('role', 'vendor')->get(['username', 'email', 'company_name', 'description', 'address', 'phone']);
        
        // Return vendors as JSON response
        return response()->json($vendors);
    }
}
