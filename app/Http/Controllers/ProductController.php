<?php

namespace App\Http\Controllers;

use Illuminate\Http\JsonResponse;

class ProductController extends Controller
{
    public function index(): JsonResponse
    {
        $products = [
            [
                'name' => 'Blue Aviator Glasses',
                'image' => 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT9_G5aIIHX0qVSowTMeGS-WzIAll_1jWoKAg&s',
                'price' => 12.99,
                'gender' => 'men',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'
            ],
            [
                'name' => 'Square Red & Navy Sunglasses',
                'image' => 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSg4fAiQ96GAxhYcmIrPFjwGYIEKRCz3uq0fw&s',
                'price' => 9.50,
                'gender' => 'men',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'
            ],
            [
                'name' => 'Cap 1',
                'image' => 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTZWcJCp2bi5DQWw6XyT8D3ZjNscC4Go3yoAw&s',
                'price' => 8.01,
                'gender' => 'men',
                'description' => 'They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
            [
                'name' => 'Cap 2',
                'image' => 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRNrzbaj7iI0KVX9dy2JtC0lBCK5MAfsB4nqQ&s',
                'price' => 9.50,
                'gender' => 'men',
                'description' => 'They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
            [
                'name' => 'Polarized Glasses',
                'image' => 'https://optical.pk/wp-content/uploads/2022/10/Stylish-Sunglasses-F5867-1.jpg',
                'price' => 15.00,
                'gender' => 'women',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'
            ],
            [
                'name' => 'Square Red & Navy Sunglasses',
                'image' => 'https://n.nordstrommedia.com/id/sr3/6231f74f-cc9b-4906-aa4c-3b3433ac94e4.jpeg?h=365&w=240&dpr=2',
                'price' => 10.00,
                'gender' => 'women',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'        
            ],
            [
                'name' => 'Cap 3',
                'image' => 'https://www.limelight.pk/cdn/shop/files/DSC_9061_4b980960-0e60-4583-8171-13aa690ffdc4.jpg?v=1720438022',
                'price' => 100.0,
                'gender' => 'women',
                'description' => 'They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
            [
                'name' => 'Cap 4',
                'image' => 'https://www.limelight.pk/cdn/shop/files/DSC05989_6c67a60a-b964-4210-8455-0d1477e5106e.jpg?v=1713940317',
                'price' => 50.00,
                'gender' => 'women',
                'description' => 'They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
            [
                'name' => 'Polarized Glasses',
                'image' => 'https://img.ebdcdn.com/product/frame/gray/mt6508_0.jpg?im=Resize,width=600,height=300,aspect=fill;UnsharpMask,sigma=1.0,gain=1.0&q=85',
                'price' => 15.00,
                'gender' => 'eyesight',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'
            ],
            [
                'name' => 'Square Red & Navy Sunglasses',
                'image' => 'https://img.ebdcdn.com/product/frame/gray/mt6508_0.jpg?im=Resize,width=600,height=300,aspect=fill;UnsharpMask,sigma=1.0,gain=1.0&q=85',
                'price' => 10.00,
                'gender' => 'eyesight',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'sunglasses'
            ],
            [
                'name' => 'Square Clear Green Sunglasses',
                'image' => 'https://img.ebdcdn.com/product/frame/gray/mt6508_0.jpg?im=Resize,width=600,height=300,aspect=fill;UnsharpMask,sigma=1.0,gain=1.0&q=85',
                'price' => 100.0,
                'gender' => 'eyesight',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
            [
                'name' => 'Aviator Shiny Gold Sunglasses',
                'image' => 'https://img.ebdcdn.com/product/frame/gray/mt6508_0.jpg?im=Resize,width=600,height=300,aspect=fill;UnsharpMask,sigma=1.0,gain=1.0&q=85',
                'price' => 50.00,
                'gender' => 'eyesight',
                'description' => 'The Black Sun Glasses are a classic and stylish choice, featuring a sleek black frame and tinted lenses. They provide both UV protection and a fashionable look.',
                'category' => 'cap'
            ],
        ];

        return response()->json($products);
    }
}
