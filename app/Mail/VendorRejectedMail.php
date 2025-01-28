<?php

namespace App\Mail;

use Illuminate\Bus\Queueable;
use Illuminate\Queue\SerializesModels;
use Illuminate\Mail\Mailable;

class VendorRejectedMail extends Mailable
{
    use Queueable, SerializesModels;

    public $vendor;
    public $reason;

    public function __construct($vendor, $reason)
    {
        $this->vendor = $vendor;
        $this->reason = $reason;
    }

    public function build()
    {
        $htmlContent = "
            <p>Dear {$this->vendor->username},</p>
            <p>We regret to inform you that your vendor application has been rejected for the following reason:</p>
            <p><strong>{$this->reason}</strong></p>
            <p>If you have any questions or would like further clarification, please contact our support team.</p>
        ";

        return $this->subject('Your Vendor Account Has Been Rejected')
                    ->html($htmlContent);
    }
}
