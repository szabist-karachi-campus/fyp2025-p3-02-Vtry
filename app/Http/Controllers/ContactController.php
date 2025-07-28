<?php

namespace App\Http\Controllers;

use App\Models\Contact;
use Illuminate\Http\Request;

class ContactController extends Controller
{
    public function submit(Request $request)
    {
        $request->validate([
            'name'    => 'required|string|max:255',
            'email'   => 'required|email|max:255',
            'message' => 'required|string',
        ]);

        // Save to DB
        Contact::create($request->only('name', 'email', 'message'));

        // Optionally: Notify Admin or Vendor (email/notification can be added here)

        return response()->json(['success' => true, 'message' => 'Message sent successfully!']);
    }
}
