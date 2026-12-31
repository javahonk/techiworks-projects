package com.example.shop;

import java.math.BigDecimal;

public class ShopApp {
    public static void main(String[] args) {
        System.out.println("Price with tax: " + Price.withTax(new BigDecimal("10.00"), 19));
    }
}
