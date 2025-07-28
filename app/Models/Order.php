<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;
use App\Models\Product;

class Order extends Model
{
    use HasFactory;

    protected $table = 'orders';

    protected $fillable = [
        'user_id',
        'product_id', 
        'total_price',
        'payment_method',
        'payment_status',
        'order_status',
        'delivery_address', 
        'order_date'
    ];

    public $timestamps = false; // If I am not using created_at/updated_at

    // Each order belongs to a user
    public function user()
    {
        return $this->belongsTo(User::class);
    }

    // Each order belongs to one product
    public function product()
    {
        return $this->belongsTo(Product::class);
    }

}
