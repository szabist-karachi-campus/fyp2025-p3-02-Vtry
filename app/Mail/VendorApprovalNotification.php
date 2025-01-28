<?php

namespace App\Mail;

use App\Models\User;
use Illuminate\Bus\Queueable;
use Illuminate\Mail\Mailable;
use Illuminate\Queue\SerializesModels;

class VendorApprovalNotification extends Mailable
{
    use Queueable, SerializesModels;

    public $user;

    public function __construct(User $user)
    {
        $this->user = $user;
    }

    public function build()
    {
        return $this->subject('Vendor Registration Pending Approval')
                    ->html(
                        '<h1>Hello, ' . $this->user->username . '</h1>' .
                        '<p>Thank you for registering as a vendor on our platform. Your application is currently under review by our admin team.</p>' .
                        '<p>We will notify you once your account has been approved.</p>' .
                        '<p>If you have any questions, please contact support.</p>'
                    );
    }
}
