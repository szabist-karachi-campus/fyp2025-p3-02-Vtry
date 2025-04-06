<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\User;
use Illuminate\Support\Facades\Mail;
use Illuminate\Support\Facades\Validator;
use Illuminate\Support\Facades\DB;
use Illuminate\Support\Facades\Hash;
use Illuminate\Support\Str;
use App\Mail\OTPMail;
use Carbon\Carbon;


class ForgotPasswordController extends Controller
{
    public function sendOTP(Request $request) {
        $request->validate([
            'email' => 'required|email|exists:users,email',
        ]);
    
          // Get the user object from the database
        $user = User::where('email', $request->email)->first();

        $otp = rand(100000, 999999);
        DB::table('password_resets')->updateOrInsert(
            ['email' => $request->email],
            ['token' => Hash::make($otp), 'created_at' => now()]
        );
    
        Mail::to($request->email)->send(new OTPMail($user, $otp));
    
        return response()->json(['status' => 'success', 'otp' => $otp]);
    }
    
    public function resetPassword(Request $request) {
        $request->validate([
            'email' => 'required|email|exists:users,email',
            'otp' => 'required|digits:6',
            'password' => 'required|min:8',
        ]);
    
        $resetData = DB::table('password_resets')->where('email', $request->email)->first();
    
        if (!$resetData || !Hash::check($request->otp, $resetData->token) || now()->subMinutes(15)->greaterThan($resetData->created_at)) {
            return response()->json(['status' => 'error', 'message' => 'Invalid or expired OTP.']);
        }
    
        User::where('email', $request->email)->update(['password' => Hash::make($request->password)]);
        DB::table('password_resets')->where('email', $request->email)->delete();
    
        return response()->json(['status' => 'success', 'message' => 'Password reset successfully.']);
    }
}
