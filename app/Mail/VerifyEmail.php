<?php

namespace App\Mail;

use App\Models\User;
use Illuminate\Bus\Queueable;
use Illuminate\Mail\Mailable;
use Illuminate\Queue\SerializesModels;

class VerifyEmail extends Mailable
{
    use Queueable, SerializesModels;

    public $user;
    public $verificationLink;
    public $generatedpassword;

    public function __construct($user, $verificationLink, $generatedpassword)
    {
        $this->user = $user;
        $this->verificationLink = $verificationLink;
        $this->password = $generatedpassword;
    }

    public function build()
    {
        return $this->subject('Email Verification')
                    ->html(
                        '<h1>Hello, ' . $this->user->username . '</h1>' .
                        '<p>Thank you for registering with us. Please click the link below to verify your email address:</p>' .
                        '<p><a href="' . $this->verificationLink . '">Verify Your Email</a></p>' .
                        '<p>Your temporary password is: <strong>' . $this->password . '</strong></p>' .
                        '<p>We recommend you log in and change your password immediately.</p>' .
                        '<p>If you didn’t create an account, no further action is required.</p>'
                    );
    }
}
