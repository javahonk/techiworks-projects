package com.example.shop;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(String text) {
        super(text);
    }
}
