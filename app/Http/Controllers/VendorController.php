<?php

namespace App\Http\Controllers;

use App\Models\User;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Facades\Mail;
use App\Mail\VerifyEmail;
use Illuminate\Support\Str;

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
        $vendors = User::where('role', 'vendor')->get(['id', 'username', 'email', 'company_name', 'description', 'address', 'phone']);
        
        // Return vendors as JSON response
        return response()->json($vendors);
    }

    public function approveVendor(Request $request, $id)
    {
        $vendor = User::where('id', $id)->where('role', 'Vendor')->first();

        if (!$vendor) {
            return response()->json(['status' => 'error', 'message' => 'Vendor not found.'], 404);
        }

        // Generate password and hash it
        $generatedPassword = Str::random(12);
        $vendor->password = Hash::make($generatedPassword);

        // Mark email as verified and clear the verification token
        $vendor->email_verified_at = now();
        $vendor->email_verification_token = null;

        // Save the updated vendor record
        $vendor->save();

        // Send the approval email with the generated password
        Mail::to($vendor->email)->send(new \App\Mail\VendorAcceptedMail($vendor, $generatedPassword));

        return response()->json(['status' => 'success', 'message' => 'Vendor approved successfully and notified via email.']);
    }

    public function rejectVendor(Request $request, $id)
    {
        // Fetch the vendor by ID
        $vendor = User::where('id', $id)->where('role', 'Vendor')->first();

        if (!$vendor) {
            return response()->json(['status' => 'error', 'message' => 'Vendor not found.'], 404);
        }

        // Send rejection email
        Mail::to($vendor->email)->send(new \App\Mail\VendorRejectedMail($vendor));

        // Delete the vendor's data from the database
        $vendor->delete();  
        
        // Return response
        return response()->json([
            'status' => 'success',
            'message' => 'Vendor rejected successfully and notified via email.',
        ]);
    }

    public function getVendorBrands(){
        $brand = User::where('role', 'vendor')
                    ->whereNotNull('company_name')
                    ->select('company_name')
                    ->distinct()
                    ->get();

        return response()->json($brand);
    }
}
