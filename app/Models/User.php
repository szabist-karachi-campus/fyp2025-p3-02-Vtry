<?php

namespace App\Models;

use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Notifications\Notifiable;
use Laravel\Sanctum\HasApiTokens;
use Illuminate\Support\Str;

class User extends Authenticatable
{
    use HasApiTokens, Notifiable;

    protected $fillable = [
        'email',
        'username',
        'password',
        'role',
        'address',
        'phone',
        'company_name',
        'description',
        'pic',
        'email_verified_at',
        'email_verification_token',
    ];

    protected $hidden = [
        'password',
    ];

    public $timestamps = false; // No timestamps in your users table

    // Generate a unique token for email verification
    public static function generateVerificationToken()
    {
        return Str::random(60);
    }

    public function favorites()
    {
        return $this->hasMany(Favorite::class);
    }
}
