<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Product extends Model
{
    use HasFactory;
     // If your table name is 'product' and not the plural 'products'
     protected $table = 'products';

    protected $fillable = [
        'name', 'image', 'price', 'gender', 'description', 'category'
    ];

   
    public $timestamps = false; // Add this line

}

