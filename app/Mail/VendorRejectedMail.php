<?php

namespace App\Mail;

use App\Models\User;
use Illuminate\Bus\Queueable;
use Illuminate\Mail\Mailable;
use Illuminate\Queue\SerializesModels;

class VendorRejectedMail extends Mailable
{
    use Queueable, SerializesModels;

    public $user;

    public function __construct(User $user)
    {
        $this->user = $user;
    }

    public function build()
    {
        return $this->subject('Vendor Application Rejected')
                    ->html(
                        '<h1>Hello, ' . $this->user->username . '</h1>' .
                        '<p>We regret to inform you that your application to become a vendor on our platform has been rejected.</p>' .
                        '<p>If you have any questions or concerns, feel free to reach out to our support team.</p>' .
                        '<p>Thank you for your understanding.</p>'
                    );
    }
}
