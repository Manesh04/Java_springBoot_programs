package com.example.annotations_practical.services;

import org.springframework.stereotype.Component;

@Component("cart-2")
public class CartServiceImpl_2 implements CartService{
    @Override
    public void addToCart() {
        System.out.println("Adding cart by cart service 2");
    }
}
