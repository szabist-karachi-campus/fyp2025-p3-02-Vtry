<?php

namespace App\Mail;

use App\Models\User;
use Illuminate\Bus\Queueable;
use Illuminate\Mail\Mailable;
use Illuminate\Queue\SerializesModels;


class OTPMail extends Mailable
{
    use Queueable, SerializesModels;

    public $user;
    public $otp;

    public function __construct($user, $otp)
    {
        $this->user = $user;
        $this->otp = $otp; // Store the OTP
    }

    public function build()
    {
        return $this->subject('Password Reset OTP')
                    ->html(
                        '<html>' .
                            '<head><title>Password Reset OTP</title></head>' .
                            '<body>' .
                                '<h3>Hello ' . $this->user->name . ',</h3>' .
                                '<p>We received a request to reset your password. Your OTP is: <strong>' . $this->otp . '</strong></p>' .
                                '<p>This OTP is valid for 15 minutes.</p>' .
                                '<p>If you did not request a password reset, please ignore this email.</p>' .
                            '</body>' .
                        '</html>'
                    );
    }
}
