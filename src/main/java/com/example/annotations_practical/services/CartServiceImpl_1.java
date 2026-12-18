package com.example.annotations_practical.services;

import org.springframework.stereotype.Component;

@Component("cart-1")
public class CartServiceImpl_1 implements CartService {
    @Override
    public void addToCart() {
        System.out.println("Adding to cart by  cart service 1");
    }
}
