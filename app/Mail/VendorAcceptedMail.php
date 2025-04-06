<?php
namespace App\Mail;

use App\Models\User;
use Illuminate\Bus\Queueable;
use Illuminate\Mail\Mailable;
use Illuminate\Queue\SerializesModels;

class VendorAcceptedMail extends Mailable
{
    use Queueable, SerializesModels;

    public $user;
    public $generatedPassword; // Ensure this is passed from the controller

    public function __construct(User $user, $generatedPassword)
    {
        $this->user = $user;
        $this->generatedPassword = $generatedPassword; // Store the password
    }

    public function build()
    {
        return $this->subject('Vendor Account Approved')
                    ->html(
                        '<h1>Congratulations, ' . $this->user->username . '</h1>' .
                        '<p>Your vendor application has been approved. You can now log in using the following temporary password:</p>' .
                        '<p><strong>' . $this->generatedPassword . '</strong></p>' .  // Show the generated password
                        '<p>If you didn’t request this, please ignore this email.</p>'
                    );
    }
}
