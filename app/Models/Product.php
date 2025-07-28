<?php

namespace App\Models;
use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;
use App\Models\Order;
use App\Models\User;


class Product extends Model
{
    protected $table = 'products';

    protected $fillable = ['user_id','name', 'price', 'description', 'image', 'category', 'gender', 'available_colors'];

    public $timestamps = true;

    public function orders(){
        return $this->hasMany(Order::class);
    }

    public function user()
    {
        return $this->belongsTo(User::class);
    }
}
