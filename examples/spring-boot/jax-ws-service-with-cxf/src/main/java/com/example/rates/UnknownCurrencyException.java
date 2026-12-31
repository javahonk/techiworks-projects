package com.example.rates;

import jakarta.xml.ws.WebFault;

@WebFault(name = "UnknownCurrency", targetNamespace = "http://example.com/rates")
public class UnknownCurrencyException extends Exception {
    public UnknownCurrencyException(String message) {
        super(message);
    }
}
